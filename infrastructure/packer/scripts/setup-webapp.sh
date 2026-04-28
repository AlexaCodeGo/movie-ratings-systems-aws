#!/bin/bash
set -euo pipefail

sudo dnf update -y
sudo dnf install -y java-21-amazon-corretto nginx mysql

sudo mkdir -p /opt/app
sudo cp /tmp/app.jar /opt/app/app.jar
sudo chown -R ec2-user:ec2-user /opt/app

sudo tee /etc/systemd/system/webapp.service >/dev/null <<'SERVICE'
[Unit]
Description=Movie Ratings Spring Boot API
After=network.target

[Service]
User=ec2-user
WorkingDirectory=/opt/app
ExecStart=/usr/bin/java -jar /opt/app/app.jar --spring.config.location=file:/opt/app/application.properties
Restart=always
RestartSec=5

[Install]
WantedBy=multi-user.target
SERVICE

sudo tee /etc/nginx/conf.d/movie-ratings.conf >/dev/null <<'NGINX'
server {
    listen 80;
    server_name _;

    location / {
        proxy_pass http://127.0.0.1:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
NGINX

sudo nginx -t
sudo systemctl daemon-reload
sudo systemctl enable webapp
sudo systemctl enable nginx
