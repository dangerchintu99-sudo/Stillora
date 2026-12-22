Set-Location "D:\Android\Projects\Framed"

if (!(Test-Path ".\FRAMED_MASTER_SPEC.md")) {
    Write-Host "Master specification missing." -ForegroundColor Red
    exit
}

Write-Host "Starting Framed development..." -ForegroundColor Cyan
claude
