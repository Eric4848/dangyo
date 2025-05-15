resource "kubernetes_config_map" "aws_auth" {
  metadata {
    name      = "aws-auth"
    namespace = "kube-system"
  }

  data = {
    mapRoles = yamlencode([
      {
        rolearn  = "arn:aws:iam::788279299502:role/dangyo-dev-eks-cluster-20250514005139162200000003"
        username = "eks-admin"
        groups   = ["system:masters"]
      }
    ])
  }
}

