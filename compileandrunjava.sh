#!/bin/bash
set -e -v

echo "Compiling..."
javac *.java

# keep this so you can have screenshot of query page
# but remember to comment it out before turn it in 
# and delete jdbc_example file
echo "Running..."
#java -cp .:mysql-connector-java-5.1.40-bin.jar jdbc_example

