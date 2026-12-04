@echo off
setlocal
cd /d "%~dp0"

if not exist "target\quan-ly-van-ban-0.0.1-SNAPSHOT.jar" (
  echo Khong tim thay file ung dung. Hay build project truoc.
  pause
  exit /b 1
)

start "Quan ly van ban - backend" /min java -jar "target\quan-ly-van-ban-0.0.1-SNAPSHOT.jar"
powershell -NoProfile -ExecutionPolicy Bypass -Command "$deadline=(Get-Date).AddMinutes(2); do { try { $response=Invoke-WebRequest -UseBasicParsing 'http://127.0.0.1:8080/management/health' -TimeoutSec 3; if ($response.StatusCode -eq 200) { $ip=(Get-NetIPAddress -AddressFamily IPv4 -InterfaceOperationalStatus Up | Where-Object { $_.IPAddress -notlike '127.*' -and $_.IPAddress -notlike '169.254.*' } | Select-Object -First 1 -ExpandProperty IPAddress); if (-not $ip) { $ip='127.0.0.1' }; Start-Process ('http://' + $ip + ':8080'); exit 0 } } catch { }; Start-Sleep -Seconds 2 } while ((Get-Date) -lt $deadline); Write-Host 'Ung dung chua khoi dong. Kiem tra SQL Server va cua so backend.'; pause"
endlocal
