# Chạy ứng dụng Java Swing + FlatLaf (Chế độ Demo)
$ErrorActionPreference = 'Stop'
$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$mvn = (Get-Command mvn -ErrorAction SilentlyContinue).Source
if (-not $mvn) {
    $nbMvn = "C:\Program Files\NetBeans-21\netbeans\java\maven\bin\mvn.cmd"
    if (Test-Path $nbMvn) { $mvn = $nbMvn }
}
if (-not $mvn) {
    throw "Không tìm thấy Maven (mvn). Hãy cài Maven hoặc mở project dung-frontend bằng NetBeans."
}

$flatlaf = Join-Path $env:USERPROFILE ".m2\repository\com\formdev\flatlaf\3.5.4\flatlaf-3.5.4.jar"
if (-not (Test-Path (Join-Path $root "target\classes\Main.class"))) {
    Write-Host "Đang biên dịch dự án dung-frontend..." -ForegroundColor Cyan
    & $mvn -o -f (Join-Path $root "pom.xml") compile test-compile
}

Write-Host "Đang mở RentChain ERP (Java Swing + FlatLaf)..." -ForegroundColor Green
java -cp "$(Join-Path $root 'target\classes');$flatlaf" Main
