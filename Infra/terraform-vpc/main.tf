provider "aws" {
  region = var.aws_region
}

module "vpc" {
  source                 = "./modules/vpc"
  aws_region             = var.aws_region
  vpc_cidr               = var.vpc_cidr
  vpc_name               = var.vpc_name
  name_prefix            = var.name_prefix
  public_subnet_a_cidr   = var.public_subnet_a_cidr
  public_subnet_c_cidr   = var.public_subnet_c_cidr
  private_subnet_a_cidr  = var.private_subnet_a_cidr
  private_subnet_c_cidr  = var.private_subnet_c_cidr
}
