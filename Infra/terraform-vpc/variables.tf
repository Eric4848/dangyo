variable "aws_region" {
  type    = string
  default = "ap-northeast-2"
}

variable "vpc_cidr" {
  type    = string
  default = "10.0.0.0/16"
}

variable "vpc_name" {
  type    = string
  default = "dangyo-vpc"
}

variable "name_prefix" {
  type    = string
  default = "dangyo"
}

variable "public_subnet_a_cidr" {
  type    = string
  default = "10.0.1.0/24"
}

variable "public_subnet_c_cidr" {
  type    = string
  default = "10.0.2.0/24"
}

variable "private_subnet_a_cidr" {
  type    = string
  default = "10.0.11.0/24"
}

variable "private_subnet_c_cidr" {
  type    = string
  default = "10.0.12.0/24"
}
variable "project" {
  type    = string
  default = "dangyo"
}

variable "env" {
  type    = string
  default = "dev"
}