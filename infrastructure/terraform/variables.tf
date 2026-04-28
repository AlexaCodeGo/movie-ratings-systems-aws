variable "project_name" {
  type        = string
  default     = "movie-ratings-platform"
  description = "Prefix used for AWS resource names."
}

variable "aws_region" {
  type        = string
  default     = "us-west-1"
  description = "AWS region for the deployment."
}

variable "availability_zone" {
  type        = string
  default     = "us-west-1a"
  description = "Availability zone used for subnets and EBS volume."
}

variable "vpc_cidr" {
  type        = string
  default     = "10.0.0.0/16"
  description = "CIDR block for the VPC."
}

variable "public_subnet_cidr" {
  type        = string
  default     = "10.0.1.0/24"
  description = "CIDR block for the public web subnet."
}

variable "private_subnet_cidr" {
  type        = string
  default     = "10.0.2.0/24"
  description = "CIDR block for the private database subnet."
}

variable "allowed_http_cidrs" {
  type        = list(string)
  default     = ["0.0.0.0/0"]
  description = "CIDR ranges allowed to access HTTP."
}

variable "allowed_ssh_cidrs" {
  type        = list(string)
  default     = ["0.0.0.0/0"]
  description = "CIDR ranges allowed to access SSH. Restrict this in production."
}

variable "instance_type" {
  type        = string
  default     = "t2.micro"
  description = "EC2 instance type for web and database nodes."
}

variable "key_name" {
  type        = string
  description = "Existing EC2 key pair name."
}

variable "webapp_ami_id" {
  type        = string
  description = "AMI ID built by Packer for the Spring Boot web application."
}

variable "mysql_ami_id" {
  type        = string
  description = "AMI ID built by Packer for the MySQL instance."
}

variable "mysql_ebs_size_gb" {
  type        = number
  default     = 100
  description = "EBS volume size for MySQL persistence."
}

variable "mysql_database" {
  type        = string
  default     = "recommend"
  description = "MySQL database name."
}

variable "mysql_user" {
  type        = string
  default     = "webapp_user"
  description = "Application database user."
}

variable "mysql_password" {
  type        = string
  sensitive   = true
  description = "Application database password."
}

variable "jwt_secret" {
  type        = string
  sensitive   = true
  description = "Base64-encoded 256-bit JWT signing secret."
}

variable "dataset_bucket" {
  type        = string
  description = "S3 bucket containing the MovieLens SQL dump and receiving backups."
}

variable "dataset_object" {
  type        = string
  default     = "movie-32m.sql"
  description = "S3 object key for the initial dataset import."
}
