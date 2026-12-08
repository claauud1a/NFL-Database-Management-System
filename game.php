
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Add Game Information</title>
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
        input[type="text"], input[type="date"], select {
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
            background-color: #ff69b4; 
            color: #fff;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            transition: background-color 0.3s ease;
        }
        input[type="submit"]:hover {
            background-color: #ff4f9e; 
        }
    </style>
</head>
<body>
    <div class="container">
        <h3>Enter information about a game to add to the database:</h3> 

        <form action="game.php" method="post">
            <label for="TeamId1">TeamId1:</label>
            <select name="TeamId1" id="TeamId1">
                <option value="1">1</option>
                <option value="2">2</option>
                <option value="3">3</option>
                <option value="4">4</option>
                <option value="5">5</option>
                <option value="6">6</option>
                <option value="7">7</option>
            </select><br>

            <label for="TeamId2">TeamId2:</label>
            <select name="TeamId2" id="TeamId2">
                <option value="1">1</option>
                <option value="2">2</option>
                <option value="3">3</option>
                <option value="4">4</option>
                <option value="5">5</option>
                <option value="6">6</option>
                <option value="7">7</option>
            </select><br>

            <label for="Score1">Score1:</label>
            <select name="Score1" id="Score1">
                <option value="1">0</option>
                <option value="3">1</option>
                <option value="5">2</option>
                <option value="1">3</option>
                <option value="4">4</option>
                <option value="6">5</option>
                <option value="9">6</option>
            </select><br>
                
            <label for="Score2">Score2:</label>
            <select name="Score2" id="Score2">
                <option value="2">0</option>
                <option value="4">1</option>
                <option value="2">2</option>
                <option value="3">3</option>
                <option value="5">4</option>
                <option value="7">5</option>
                <option value="11">6</option>
            </select><br>

            <label for="Date">Date:</label>
            <input type="date" name="Date" id="Date"><br>

            <input type="submit" name="submit" value="Submit">
        </form>
        <a href="home.php" class="home-btn">Home</a>
    </div>
</body>
</html>

<?php
if (isset($_POST['submit'])) {
    
    $TeamId1 = escapeshellarg($_POST['TeamId1']);
    $TeamId2 = escapeshellarg($_POST['TeamId2']);
    $Score1 = escapeshellarg($_POST['Score1']);
    $Score2 = escapeshellarg($_POST['Score2']);
    $Date = escapeshellarg($_POST['Date']);

    $command = 'java -cp .:mysql-connector-java-5.1.40-bin.jar game.java ' . $TeamId1 . ' ' . $TeamId2 . ' ' . $Score1 . ' ' . $Score2 . ' ' . $Date;
    $escaped_command = escapeshellcmd($command);
    echo "<p>Command: $command</p>";
    system($escaped_command);
}
?>
