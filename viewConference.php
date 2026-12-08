<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View Conference</title>
</head>
<body>
    <a href="home.php">Home</a>
</body>
</html>
<?php


    $command = 'java -cp .:mysql-connector-java-5.1.40-bin.jar viewConference.java ' ;
    $escaped_command = escapeshellcmd($command);
    echo "<p>Command: $command</p>";
    system($escaped_command);

?>
