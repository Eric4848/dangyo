output "cluster_name" {
  description = "EKS 클러스터 이름"
  value       = module.eks.cluster_name
}

output "cluster_endpoint" {
  description = "EKS 클러스터 API 엔드포인트"
  value       = module.eks.cluster_endpoint
}

output "cluster_certificate_authority_data" {
  description = "EKS 클러스터의 CA 인증서 데이터"
  value       = module.eks.cluster_certificate_authority_data
}

output "eks_node_group_role_arn" {
  description = "EKS 관리형 노드 그룹의 IAM 역할 ARN"
  value = module.eks.eks_managed_node_groups["default_node_group"].iam_role_arn
}
