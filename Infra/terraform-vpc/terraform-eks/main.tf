## 📄 terraform-eks/main.tf

data "terraform_remote_state" "vpc" {
  backend = "local"

  config = {
    path = "../terraform.tfstate"
  }
}


module "eks" {
  source  = "terraform-aws-modules/eks/aws"
  version = "20.36.0"

  cluster_name    = var.cluster_name
  cluster_version = var.cluster_version
  subnet_ids      = data.terraform_remote_state.vpc.outputs.private_subnet_ids
  vpc_id          = data.terraform_remote_state.vpc.outputs.vpc_id

  enable_irsa = true

  eks_managed_node_groups = {
    default_node_group = {
      desired_size   = 2
      max_size       = 2
      min_size       = 1
      instance_types = ["t3.micro"]
      capacity_type  = "ON_DEMAND"
      name           = "${var.cluster_name}-n"
    }
  }

  tags = {
    Environment = var.environment
    Terraform   = "true"
    Project     = "dangyo"
  }
}
module "aws_auth" {
  source = "terraform-aws-modules/eks/aws//modules/aws-auth"
  version = "20.36.0"

  depends_on = [module.eks]

  role_mappings = [
    {
      rolearn  = "arn:aws:iam::788279299502:role/dangyo-dev-eks-cluster-20250514005139162200000003"
      username = "eks-admin"
      groups   = ["system:masters"]
    }
  ]

  # 이 값을 명시해줘야 합니다. cluster_name이 아닌 name입니다!
  name = var.cluster_name
}




# EKS 클러스터 보안 그룹에 443 포트 인바운드 허용 규칙 추가
resource "aws_security_group_rule" "eks_ingress_from_bastion" {
  type                     = "ingress"
  from_port                = 443
  to_port                  = 443
  protocol                 = "tcp"
  security_group_id        = module.eks.cluster_security_group_id
  source_security_group_id = aws_security_group.bastion.id
  description              = "Allow Bastion to access EKS API via HTTPS"
}




# 보안 그룹: SSH 접근만 허용
resource "aws_security_group" "bastion" {
  name        = "bastion-sg"
  description = "Allow SSH to Bastion"
  vpc_id      = data.terraform_remote_state.vpc.outputs.vpc_id

  ingress {
    from_port   = 22
    to_port     = 22
    protocol    = "tcp"
    cidr_blocks = [var.bastion_ingress_cidr]
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }

  tags = {
    Name        = "bastion-sg"
    Environment = "dev"
    Terraform   = "true"
  }
}

# EC2 인스턴스: 퍼블릭 서브넷에 배치
resource "aws_instance" "bastion" {
  ami                    = var.bastion_ami_id
  instance_type          = "t3.micro"
  key_name               = var.key_name
  subnet_id              = data.terraform_remote_state.vpc.outputs.public_subnet_ids[0]
  vpc_security_group_ids = [aws_security_group.bastion.id]
  associate_public_ip_address = true

  tags = {
    Name        = "bastion-host"
    Environment = "dev"
    Terraform   = "true"
  }
}

resource "aws_eip" "bastion_eip" {
  instance = aws_instance.bastion.id
  vpc      = true
}

output "bastion_public_ip" {
  description = "Bastion 고정 퍼블릭 IP"
  value       = aws_eip.bastion_eip.public_ip
}
