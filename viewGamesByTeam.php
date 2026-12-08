<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>View game by team</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            background-color: #f2f2f2;
        }
        .container {
            border: 2px solid #ddd;
            border-radius: 10px;
            padding: 20px;
            background-color: #fff;
            box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
        }
        h3 {
            text-align: center;
            margin-top: 0;
            color: #333;
        }
        form {
            margin-top: 20px;
        }
        label {
            display: block;
            margin-bottom: 5px;
        }
        select {
            width: 200px;
            margin-bottom: 10px;
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 4px;
            box-sizing: border-box;
        }
        input[type="submit"] {
            width: 100%;
            padding: 10px 20px;
            background-color: #ff69b4;   /* pink */
            color: #fff;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }
        input[type="submit"]:hover {
            background-color: #ff4f9e;   /* dark pink */
        }
    </style>
</head>
<body>
    <div class="container">
        <h3>Enter Team ID:</h3>

        <form action="viewGamesByTeam.php" method="post">
            <label for="TeamId">TeamId:</label>
            <select name="TeamId" id="TeamId">
                <option value="1">1</option>
                <option value="2">2</option>
                <option value="3">3</option>
                <option value="4">4</option>
                <option value="5">5</option>
                <option value="6">6</option>
                <option value="7">7</option>
            </select><br>


            <input type="submit" name="submit" value="Submit">
        </form>
        <a href="home.php" class="home-btn">Home</a>
    </div>
</body>
</html>


<?php
if (isset($_POST['submit'])) {
    $TeamId = escapeshellarg($_POST['TeamId']);
    

    $command = 'java -cp .:mysql-connector-java-5.1.40-bin.jar viewGamesByTeam.java ' . $TeamId;
    $escaped_command = escapeshellcmd($command);
    echo "<p>Command: $command</p>";
    // Execute the command
    system($escaped_command);
}
?>
