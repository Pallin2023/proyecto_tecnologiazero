@echo off
echo Iniciando respaldo de TecnologiaZero...

if not exist backups mkdir backups

"C:\Program Files\MySQL\MySQL Server 9.3\bin\mysqldump.exe" -u root -p tecnologia_zero > backups\tecnologia_zero_backup.sql

if %errorlevel% equ 0 (
    echo Respaldo terminado correctamente.
) else (
    echo Ocurrio un error al generar el respaldo.
)

pause