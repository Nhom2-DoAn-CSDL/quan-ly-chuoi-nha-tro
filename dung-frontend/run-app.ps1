# Chạy ứng dụng RentChain ERP (Tự động nối SQL Server thật nếu đã tạo application.properties; ngược lại mở Demo)
param([switch]$Demo)
$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$mvn = (Get-Command mvn -ErrorAction SilentlyContinue).Source
if (-not $mvn) {
    $nbMvn = "C:\Program Files\NetBeans-21\netbeans\java\maven\bin\mvn.cmd"
    if (Test-Path $nbMvn) { $mvn = $nbMvn }
}
if (-not $mvn) {
    throw "Không tìm thấy Maven (mvn). Hãy mở project dung-frontend bằng Apache NetBeans 21."
}

$flatlaf = Join-Path $env:USERPROFILE ".m2\repository\com\formdev\flatlaf\3.5.4\flatlaf-3.5.4.jar"
$jdbc = Join-Path $env:USERPROFILE ".m2\repository\com\microsoft\sqlserver\mssql-jdbc\13.4.0.jre11\mssql-jdbc-13.4.0.jre11.jar"

Write-Host "Đang biên dịch (Maven offline)..." -ForegroundColor Cyan
& $mvn -o -f (Join-Path $root "pom.xml") compile test-compile
if ($LASTEXITCODE -ne 0) { throw "Build thất bại!" }

$cp = "$(Join-Path $root 'target\classes');$flatlaf;$jdbc"
if ($Demo) {
    Write-Host "Đang mở RentChain ERP ở CHẾ ĐỘ DEMO..." -ForegroundColor Yellow
    java -cp $cp Main --demo
} else {
    Write-Host "Đang mở RentChain ERP (tự động nhận diện SQL Server qua application.properties)..." -ForegroundColor Green
    java -cp $cp Main
}
