## 📄 terraform-eks/variables.tf

variable "cluster_name" {
  description = "EKS 클러스터 이름"
  type        = string
}

variable "cluster_version" {
  description = "EKS 클러스터 버전"
  type        = string
  default     = "1.29"
}


variable "environment" {
  description = "환경 이름 (dev, prd 등)"
  type        = string
  default     = "dev"
}


variable "bastion_ingress_cidr" {
  description = "Bastion 접근 허용 CIDR (ex: 내 공인 IP/32)"
  type        = string
}


variable "bastion_ami_id" {
  description = "Bastion EC2에서 사용할 AMI ID"
  type        = string
}

variable "key_name" {
  description = "EC2 SSH 접속용 Key Pair 이름"
  type        = string
}
