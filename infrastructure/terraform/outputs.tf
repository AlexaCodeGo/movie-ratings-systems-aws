output "webapp_public_ip" {
  value       = aws_instance.webapp.public_ip
  description = "Public IP address for the Spring Boot API."
}

output "mysql_private_ip" {
  value       = aws_instance.mysql.private_ip
  description = "Private IP address for the MySQL instance."
}

output "vpc_id" {
  value       = aws_vpc.main.id
  description = "VPC ID created for the platform."
}
