$files = Get-ChildItem -Path "d:\test01\Second-hand trading\src\main\resources\static" -Filter *.html
foreach ($file in $files) {
    $content = Get-Content -Path $file.FullName -Raw
    $newContent = $content -Replace "http://localhost:8080/api", "http://localhost:8081/api"
    Set-Content -Path $file.FullName -Value $newContent -Encoding UTF8
}
