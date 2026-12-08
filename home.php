<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Main Menu</title>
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
            text-align: center;
        }
        .btn {
            display: block;
            padding: 10px 20px;
            margin: 10px auto;
            background-color: #ff69b4; 
            color: #fff;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.3s ease;
            text-decoration: none;
            
        }
        .btn:hover {
            background-color: #ff4f9e; 
        }
    </style>
</head>
<body>
    <div class="container">
        <h3>NFL Database:</h3>
        <a href="game.php" class="btn">Add Game</a>
        <a href="player.php" class="btn">Add Player</a>
        <a href="viewAllPlayers.php" class="btn">View Players by Team</a>
        <a href="viewAllPlayersByPosition.php" class="btn">View Players by Position</a>
        <a href="viewConference.php" class="btn">View Players sorted by conference</a>
        <a href="viewGamesByTeam.php" class="btn">View Games by Team</a>
        <a href="viewResultsOnDate.php" class="btn">View all results on a given day</a>
        <form method="post">
            <!-- Button to create the database -->
            <button type="submit" class="btn" name="create">Create Database</button>        
        </form>

        
    </div>
</body>
</html>

<?php
if (isset($_POST['create'])) {
    // Construct the command to call Java program with player info
    $command = 'java -cp .:mysql-connector-java-5.1.40-bin.jar home.java ';
    $escaped_command = escapeshellcmd($command);
    //echo "<p>Command: $command</p>";
    
    // Execute the command
    system($escaped_command);
}
?>