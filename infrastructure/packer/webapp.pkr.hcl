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

variable "app_jar_path" {
  type        = string
  default     = "../../app/target/movie-ratings-platform-0.0.1-SNAPSHOT.jar"
  description = "Path to the packaged Spring Boot application JAR."
}

source "amazon-ebs" "webapp" {
  ami_name                    = "movie-ratings-webapp-{{timestamp}}"
  instance_type               = "t2.micro"
  region                      = var.aws_region
  source_ami                  = var.source_ami
  ssh_username                = "ec2-user"
  subnet_id                   = var.subnet_id
  security_group_id           = var.security_group_id
  associate_public_ip_address = true

  tags = {
    Name = "movie-ratings-webapp"
  }
}

build {
  sources = ["source.amazon-ebs.webapp"]

  provisioner "file" {
    source      = var.app_jar_path
    destination = "/tmp/app.jar"
  }

  provisioner "shell" {
    script = "scripts/setup-webapp.sh"
  }
}
