#!/bin/bash
set -euo pipefail

: "${MYSQL_HOST:?MYSQL_HOST is required}"
: "${MYSQL_DATABASE:?MYSQL_DATABASE is required}"
: "${MYSQL_USER:?MYSQL_USER is required}"
: "${MYSQL_PASSWORD:?MYSQL_PASSWORD is required}"
: "${S3_BACKUP_BUCKET:?S3_BACKUP_BUCKET is required}"

BACKUP_DIR="${BACKUP_DIR:-./backups}"
RETENTION_DAYS="${RETENTION_DAYS:-7}"
TIMESTAMP="$(date +%Y%m%d-%H%M%S)"
BACKUP_FILE="${BACKUP_DIR}/${MYSQL_DATABASE}-${TIMESTAMP}.sql.gz"

mkdir -p "$BACKUP_DIR"

mysqldump \
  --host="$MYSQL_HOST" \
  --user="$MYSQL_USER" \
  --password="$MYSQL_PASSWORD" \
  --single-transaction \
  --quick \
  --lock-tables=false \
  "$MYSQL_DATABASE" | gzip > "$BACKUP_FILE"

aws s3 cp "$BACKUP_FILE" "s3://${S3_BACKUP_BUCKET}/"
find "$BACKUP_DIR" -name "${MYSQL_DATABASE}-*.sql.gz" -type f -mtime +"$RETENTION_DAYS" -delete

echo "Backup uploaded to s3://${S3_BACKUP_BUCKET}/$(basename "$BACKUP_FILE")"
