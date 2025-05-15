variable "aws_region" {
  type        = string
  default     = "ap-northeast-2"
  description = "AWS Region"
}

variable "vpc_cidr" {
  type        = string
  default     = "10.0.0.0/16"
  description = "VPC CIDR block"
}

variable "vpc_name" {
  type        = string
  default     = "dangyo-vpc"
  description = "VPC Name"
}

variable "name_prefix" {
  type        = string
  default     = "dangyo"
  description = "Prefix for all resource names"
}

variable "public_subnet_a_cidr" {
  type        = string
  default     = "10.0.1.0/24"
}

variable "public_subnet_c_cidr" {
  type        = string
  default     = "10.0.2.0/24"
}

variable "private_subnet_a_cidr" {
  type        = string
  default     = "10.0.11.0/24"
}

variable "private_subnet_c_cidr" {
  type        = string
  default     = "10.0.12.0/24"
}
variable "project" {
  type    = string
  default = "dangyo"
}

variable "env" {
  type    = string
  default = "dev"
}