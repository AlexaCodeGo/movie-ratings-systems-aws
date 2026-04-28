# Cloud-Native Distributed Movie Ratings Platform

A portfolio-ready backend project that serves movie metadata and rating aggregation through authenticated REST APIs, then deploys the service on AWS with infrastructure as code, immutable AMIs, monitoring, and database backup automation.

## Resume Summary

**Cloud-Native Distributed Movie Ratings Platform | AWS, Spring Boot, Terraform**

- Built a Spring Boot REST API for a movie ratings platform over large-scale MovieLens datasets, supporting JWT authentication, movie lookup, rating aggregation, health checks, and EC2 metadata APIs.
- Architected a 2-tier AWS infrastructure with Terraform across public/private subnets, isolating the MySQL database from public traffic while using EBS-backed persistence to improve data durability.
- Automated infrastructure provisioning, AMI builds, and EC2 deployment with Terraform, Packer, and GitHub Actions, improving release repeatability and operational visibility through CloudWatch monitoring and MySQL-to-S3 backups.

## Architecture

```
Client
  |
  v
Nginx on EC2 public subnet
  |
  v
Spring Boot REST API
  |
  v
MySQL on EC2 private subnet + EBS volume
  |
  +--> S3 dataset import and backup storage
  +--> CloudWatch metrics and dashboards
```

## Tech Stack

- Java 21, Spring Boot 3, Spring Security, JWT, JPA, Maven
- MySQL 8, HikariCP, MovieLens-style relational schema
- AWS EC2, VPC, public/private subnets, Security Groups, IAM, EBS, S3, CloudWatch
- Terraform, Packer, GitHub Actions CI

## Features

- User registration and login with BCrypt password hashing
- Stateless JWT-protected movie, rating, and link APIs
- Health check endpoint that verifies database connectivity
- EC2 metadata endpoint for cloud runtime visibility
- Terraform-managed 2-tier AWS infrastructure
- Packer-built WebApp and MySQL AMIs
- MySQL backup script that compresses dumps and uploads them to S3

## Project Structure

```
.
├── app/                         # Spring Boot backend
├── docs/API.md                  # REST API examples
├── infrastructure/
│   ├── packer/                  # AMI build templates
│   └── terraform/               # AWS infrastructure
├── scripts/backup-mysql-to-s3.sh
├── docker-compose.yml           # Local MySQL for development
└── .github/workflows/ci.yml     # Build and validation pipeline
```

## Local Development

Start MySQL:

```bash
docker compose up -d mysql
```

Run the application:

```bash
cd app
mvn spring-boot:run
```

Run tests:

```bash
cd app
mvn test
```

The application reads configuration from environment variables. Start with `.env.example` and override values for your machine.

## AWS Deployment Outline

1. Build the application JAR:

```bash
cd app
mvn clean package
```

2. Build AMIs with Packer from `infrastructure/packer`.

3. Copy `infrastructure/terraform/terraform.tfvars.example` to `terraform.tfvars` and fill in AMI IDs, key pair, database password, JWT secret, and S3 bucket.

4. Provision infrastructure:

```bash
cd infrastructure/terraform
terraform init
terraform plan
terraform apply
```

## Security Notes

- No real secrets, SSH keys, AMI IDs, or private repository URLs are committed.
- `terraform.tfvars`, `.env`, private keys, state files, logs, and generated backups are ignored.
- For production, restrict SSH access to your IP and replace all demo secrets.

## Dataset

This project is designed for MovieLens-style movie, genre, link, tag, and rating tables. For a public portfolio repo, keep large datasets outside Git and import them from S3 or local SQL dumps.
