#!/bin/bash
set -euo pipefail

sudo dnf update -y
sudo dnf install -y mysql-server

sudo systemctl enable mysqld
sudo systemctl start mysqld

sudo mkdir -p /var/lib/mysql
sudo chown -R mysql:mysql /var/lib/mysql
