# Script to download and start Redis on Windows
Write-Host "Starting Redis Server..." -ForegroundColor Green

# Check if Redis is already installed
$redisPath = "C:\Program Files\Redis\redis-server.exe"
$localRedisPath = ".\redis\redis-server.exe"

if (Test-Path $redisPath) {
    Write-Host "Found Redis at: $redisPath" -ForegroundColor Green
    & $redisPath
} elseif (Test-Path $localRedisPath) {
    Write-Host "Found Redis at: $localRedisPath" -ForegroundColor Green
    & $localRedisPath
} else {
    Write-Host "Redis not found. Please install Redis:" -ForegroundColor Yellow
    Write-Host "1. Download from: https://github.com/microsoftarchive/redis/releases" -ForegroundColor Yellow
    Write-Host "2. Or use Docker: docker run -d -p 6379:6379 redis" -ForegroundColor Yellow
    Write-Host "3. Or use WSL: wsl sudo service redis-server start" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "For quick setup with Chocolatey:" -ForegroundColor Cyan
    Write-Host "choco install redis-64" -ForegroundColor Cyan
    exit 1
}
