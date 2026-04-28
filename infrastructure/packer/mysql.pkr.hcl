packer {
  required_plugins {
    amazon = {
      source  = "github.com/hashicorp/amazon"
      version = "~> 1"
    }
  }
}

variable "aws_region" {
  type    = string
  default = "us-west-1"
}

variable "source_ami" {
  type        = string
  description = "Amazon Linux 2023 source AMI."
}

variable "subnet_id" {
  type        = string
  description = "Subnet used while building the AMI."
}

variable "security_group_id" {
  type        = string
  description = "Security group used while building the AMI."
}

source "amazon-ebs" "mysql" {
  ami_name                    = "movie-ratings-mysql-{{timestamp}}"
  instance_type               = "t2.micro"
  region                      = var.aws_region
  source_ami                  = var.source_ami
  ssh_username                = "ec2-user"
  subnet_id                   = var.subnet_id
  security_group_id           = var.security_group_id
  associate_public_ip_address = true

  tags = {
    Name = "movie-ratings-mysql"
  }
}

build {
  sources = ["source.amazon-ebs.mysql"]

  provisioner "shell" {
    script = "scripts/setup-mysql.sh"
  }
}
