$ErrorActionPreference = "Stop"

$env:JAVA_HOME = "C:\Users\Jose\tools\jdk-17.0.12+7"
$env:Path = "C:\Users\Jose\tools\jdk-17.0.12+7\bin;C:\Users\Jose\tools\apache-maven-3.9.9\bin;" + $env:Path

mvn -B test
