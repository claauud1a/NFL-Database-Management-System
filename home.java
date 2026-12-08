import java.sql.SQLException;

public class home {
    public static void main(String[] args) throws SQLException {
        String Username = "camercad"; // Change to your own username
        String mysqlPassword = "quitu9uX"; // Change to your own mysql Password

        // Connect to the database
        jdbc_db myDB = new jdbc_db();
        myDB.connect(Username, mysqlPassword);
        myDB.initDatabase();

        if (!myDB.checkTableExists("Team")) {
            myDB.createTable("Team",
                    " TeamId INT PRIMARY KEY, Location VARCHAR(50), Nickname VARCHAR(50), Conference VARCHAR(3), Division VARCHAR(20)");
            // insert data into the Team table
            myDB.insert("Team", "1, 'Kansas City', 'Chiefs', 'AFC', 'West'");
            myDB.insert("Team", "2, 'Dallas', 'Cowboys', 'NFC', 'East'");
            myDB.insert("Team", "3, 'New England', 'Patriots', 'AFC', 'East'");
            myDB.insert("Team", "4, 'Green Bay', 'Packers', 'NFC', 'North'");
            myDB.insert("Team", "5, 'San Francisco', '49ers', 'NFC', 'West'");
            myDB.insert("Team", "6, 'Pittsburgh', 'Steelers', 'AFC', 'North'");
            myDB.insert("Team", "7, 'Los Angeles', 'Rams', 'NFC', 'West'");
            myDB.insert("Team", "8, 'Buffalo', 'Bills', 'AFC', 'East'");
            myDB.insert("Team", "9, 'Tampa Bay', 'Buccaneers', 'NFC', 'South'");
        }

        // Check if the Game table exists
        if (!myDB.checkTableExists("Game")) {
            myDB.createTable("Game",
                    "GameId INT PRIMARY KEY, TeamId1 INT, TeamId2 INT, Score1 INT, Score2 INT, Date DATE, FOREIGN KEY (TeamId1) REFERENCES Team(TeamId), FOREIGN KEY (TeamId2) REFERENCES Team(TeamId)");
            // insert data into the Game table
            myDB.insert("Game", "1, 1, 2, 35, 31, '2023-09-09'");
            myDB.insert("Game", "2, 3, 4, 21, 17, '2023-09-10'");
            myDB.insert("Game", "3, 5, 6, 28, 24, '2023-09-10'");
        }

        // Check if the Player table exists
        if (!myDB.checkTableExists("Player")) {
            myDB.createTable("Player",
                    "PlayerId INT PRIMARY KEY, TeamId INT, Name VARCHAR(20), Position VARCHAR(20), FOREIGN KEY (TeamId) REFERENCES Team(TeamId)");
            // insert data into the Player table
            myDB.insert("Player", "1, 1, 'Patrick Mahomes', 'Quarterback'");
            myDB.insert("Player", "2, 2, 'Dak Prescott', 'Quarterback'");
            myDB.insert("Player", "3, 3, 'Tom Brady', 'Quarterback'");
        }

        myDB.disConnect();
    }
}