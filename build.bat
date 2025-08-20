@echo off
REM Maven ile derleme ve çalıştırma scripti

echo Derleme basliyor...
mvn compile

IF ERRORLEVEL 1 (
    echo Derleme hatasi olustu. Lutfen dosyalari kontrol edin.
    pause
    exit /b 1
)

echo Derleme tamamlandi.
echo Program calistiriliyor...
mvn exec:java
pause
