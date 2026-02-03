SET NAME=%1
IF EXIST output.csv DEL /F output.csv
IF EXIST output RMDIR /S /Q output
start jmeter -n -t ..\plans\%NAME%.jmx -l output.csv -e -o output