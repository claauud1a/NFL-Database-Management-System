import java.sql.*;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class jdbc_example {

    private Connection connection;
    private Statement statement;

    public jdbc_example() {
        connection = null;
        statement = null;
    }

    public static void main(String[] args) throws SQLException {
        String Username = "utho"; // Change to your own username
        String mysqlPassword = "oop1Paek"; // Change to your own mysql Password

        jdbc_example test = new jdbc_example();
        test.initDatabase(Username, mysqlPassword);

        //create the tables
        test.createTable("Team", " TeamId INT PRIMARY KEY, Location VARCHAR(50), Nickname VARCHAR(50), Conference VARCHAR(3), Division VARCHAR(20)");
        test.createTable("Game", "GameId INT PRIMARY KEY, TeamId1 INT, TeamId2 INT, Score1 INT, Score2 INT, Date DATE, FOREIGN KEY (TeamId1) REFERENCES Team(TeamId), FOREIGN KEY (TeamId2) REFERENCES Team(TeamId)");
        test.createTable("Player", "PlayerId INT PRIMARY KEY, TeamId INT, PlayerName VARCHAR(20), Position VARCHAR(20), FOREIGN KEY (TeamId) REFERENCES Team(TeamId)");

        Scanner scanner = new Scanner(System.in);
        boolean quit = false;
        while (!quit) {
            System.out.println("Menu:");
            System.out.println("1) Add Game");
            System.out.println("2) Add Player");
            System.out.println("3) View all the players on a team");
            System.out.println("4) View all the a players in a given position on any team");
            System.out.println("5) View all teams arranged by conference");
            System.out.println("6) View all games played by a given team");
            System.out.println("7) View all results on a given date");
            System.out.println("8) Quit!");

            //Scanner scanner = new Scanner(System.in);
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            
            switch (choice) {
                case 1:
                    test.addGame();
                    break;
                case 2:
                    test.addPlayer();
                    break;
                case 3:
                    test.viewAllPlayers();
                    break;
                case 4:
                    test.viewAllPlayersByPosition();
                    break;
                case 5:
                    test.viewAllTeamsByConference();
                    break;
                case 6:
                    test.viewAllGamesByTeam();
                    break;
                case 7: 
                    test.viewAllResultsOnDate();
                    break;
                case 8:
                    System.out.println("Quitting...");
                    quit = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
            //scanner.close();
        }
        scanner.close();
        test.disConnect();
    }

       // Create a table only if it doesn't already exist
   public void createTable(String tableName, String columns) {
    // Check if the table already exists
    if (!tableExists(tableName)) {
        String query = "CREATE TABLE " + tableName + " (" + columns + ")";

        try {
            statement.executeUpdate(query);
            System.out.println("Table '" + tableName + "' created successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    } else {
        System.out.println("Table '" + tableName + "' already exists.");
    }
}

// Helper method to check if a table exists
private boolean tableExists(String tableName) {
    try {
        DatabaseMetaData dbm = connection.getMetaData();
        ResultSet tables = dbm.getTables(null, null, tableName, null);
        if (tables.next()) {
            return true; // Table exists
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false; // Table does not exist
}


    // Execute an SQL query passed in as a String parameter
    // and print the resulting relation
    public ResultSet rawQuery(String q) {
        ResultSet resultSet = null;

        try {
        resultSet = statement.executeQuery(q);
        } catch (SQLException e) {
        e.printStackTrace();
        }

        return resultSet;
    }

    public void connect(String Username, String mysqlPassword) throws SQLException {
        try {
            String url = "jdbc:mysql://localhost/" + Username + "?useSSL=false";
            connection = DriverManager.getConnection(url, Username, mysqlPassword);
        } catch (Exception e) {
            throw e;
        }
    }

    public void disConnect() throws SQLException {
        connection.close();
        statement.close();
    }

    public void query(String q) {
        try {
            ResultSet resultSet = statement.executeQuery(q);
            System.out.println("---------------------------------");
            System.out.println("Query: \n" + q + "\n\nResult: ");
            print(resultSet);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void print(ResultSet resultSet) throws SQLException {
        ResultSetMetaData metaData = resultSet.getMetaData();
        int numColumns = metaData.getColumnCount();
        printHeader(metaData, numColumns);
        printRecords(resultSet, numColumns);
    }

    public void printHeader(ResultSetMetaData metaData, int numColumns) throws SQLException {
        for (int i = 1; i <= numColumns; i++) {
            if (i > 1)
                System.out.print(",  ");
            System.out.print(metaData.getColumnName(i));
        }
        System.out.println();
    }

    public void printRecords(ResultSet resultSet, int numColumns) throws SQLException {
        String columnValue;
        while (resultSet.next()) {
            for (int i = 1; i <= numColumns; i++) {
                if (i > 1)
                    System.out.print(",  ");
                columnValue = resultSet.getString(i);
                System.out.print(columnValue);
            }
            System.out.println("");
        }
    }

    public void insert(String table, String values) {
        String q = "INSERT into " + table + " values (" + values + ")";
        try {
            statement.executeUpdate(q);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void initDatabase(String Username, String Password) throws SQLException {
        connect(Username, Password);
        statement = connection.createStatement();
    }

    public String getCurrentTime() {
        return new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date());
    }

    public String getCurrentDate() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd").format(new java.util.Date());
    }

    public void addGame() {
        Scanner scanner = new Scanner(System.in);
        // Implementation for adding a game
        System.out.print("Enter TeamId1: ");
        int teamId1 = scanner.nextInt();
        System.out.print("Enter TeamId2: ");
        int teamId2 = scanner.nextInt();
        System.out.print("Enter Score1: ");
        int score1 = scanner.nextInt();
        System.out.print("Enter Score2: ");
        int score2 = scanner.nextInt();
        System.out.print("Enter Date (yyyy-mm-dd): ");
        String date = scanner.next();

        try{
            //get new gameId
            String query = "select IFNULL(max(GameId), 0) AS max FROM Game";
            ResultSet result = this.rawQuery(query);
            int gameId = 1;
            if (result.next()) // get first row of result set
                gameId += result.getInt("max");

            insert("Game", gameId  + ", " + teamId1 + ", " + teamId2 + ", " + score1 + ", " + score2 + ", '" + date + "'");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
    }
    public void addPlayer(){
        Scanner scanner = new Scanner(System.in);
        // Implementation for adding a player
        System.out.print("Enter TeamId: ");
        int teamId = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter PlayerName: ");
        String playerName = scanner.nextLine();
        System.out.print("Enter Position: ");
        String position = scanner.nextLine();

        int PlayerId = 0;
        //get the most recent player id and increment by 1
        try{
            String query = "select IFNULL(max(PlayerId), 0) AS max FROM Player";
            ResultSet result = this.rawQuery(query);
            int playerId = 1;
            if (result.next()) // get first row of result set
                playerId += result.getInt("max");

            PlayerId = playerId;
        }catch (SQLException e) {
            e.printStackTrace();
        }
        

        //check if the teamID exists in the Team table
        String q = "SELECT * FROM Team WHERE TeamId = " + teamId;
        try {
            ResultSet resultSet = this.rawQuery(q);
            if (!resultSet.next()) {
                System.out.println("Error: Team not found in the database.");
                return;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        if(PlayerId != 0)
            insert("Player", PlayerId + ", " + teamId + ", '" + playerName + "', '" + position + "'");
        
        //scanner.close();
    }

    public void viewAllPlayers(){
        Scanner scanner = new Scanner(System.in);
        // Implementation for viewing all the players on a team
        System.out.print("Enter TeamId: ");
        int teamId = scanner.nextInt();

        
        try {
            //View all the players on a team (you don't need to populate the tables with all the players in the league, just a few players on each team, eg quarterback, runningback, safety)
            String sql = "SELECT * FROM Player WHERE TeamId = ?";
            PreparedStatement ps = this.connection.prepareStatement(sql);
            ps.setInt(1, teamId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("PlayerId: " + rs.getInt("PlayerId") + " TeamId: " + rs.getInt("TeamId") + " Name: " + rs.getString("Name") + " Position: " + rs.getString("Position"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        //scanner.close();
    }

    public void viewAllPlayersByPosition(){
        Scanner scanner = new Scanner(System.in);
        // Implementation for viewing all the players in a given position on any team
        System.out.print("Enter Position: ");
        String position = scanner.nextLine();
        try {
            //View all the players on a team (you don't need to populate the tables with all the players in the league, just a few players on each team, eg quarterback, runningback, safety)
            String sql = "SELECT * FROM Player WHERE Position = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, position);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                System.out.println("PlayerId: " + rs.getInt("PlayerId") + " TeamId: " + rs.getInt("TeamId") + " Name: " + rs.getString("Name") + " Position: " + rs.getString("Position"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        //scanner.close();
    }

    public void viewAllTeamsByConference(){
        
        try {
            // SQL query to calculate wins and sort by conference and overall wins
            String sql = "SELECT T.TeamId, T.Location, T.Nickname, T.Conference, T.Division, COALESCE(SUM(" +
                        "CASE " +
                        " WHEN G.TeamId1 = T.TeamId AND G.Score1 > G.Score2 THEN 1 " +
                        " WHEN G.TeamId2 = T.TeamId AND G.Score2 > G.Score1 THEN 1 " +
                        " ELSE 0 " +
                        "END), 0) AS WinsOverall " +
                        "FROM Team T " +
                        "LEFT JOIN Game G " +
                        "ON T.TeamId = G.TeamId1 OR T.TeamId = G.TeamId2 " +
                        "GROUP BY T.TeamId, T.Location, T.Nickname, T.Conference, T.Division " +
                        "ORDER BY T.Conference ASC, WinsOverall DESC";
            
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                System.out.println(
                    "TeamId: " + rs.getInt("TeamId") +
                    " Location: " + rs.getString("Location") +
                    " Nickname: " + rs.getString("Nickname") +
                    " Conference: " + rs.getString("Conference") +
                    " Division: " + rs.getString("Division") +
                    " WinsOverall: " + rs.getInt("WinsOverall")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void viewAllGamesByTeam(){
        Scanner scanner = new Scanner(System.in);
        // Implementation for viewing all games played by a given team
        System.out.print("Enter TeamId: ");
        int teamId = scanner.nextInt();

        
        try {
            //View all games played by a given team (display the Team location, their nickname, and each result. Include their opponent's location and nickame, the date of the game, and the score. Indicate whether the won or lost.)
            String sql = "SELECT * FROM Game WHERE TeamId1 = ? OR TeamId2 = ?";
            PreparedStatement ps = this.connection.prepareStatement(sql);
            ps.setInt(1, teamId);
            ps.setInt(2, teamId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int teamId1 = rs.getInt("TeamId1");
                int teamId2 = rs.getInt("TeamId2");
                int score1 = rs.getInt("Score1");
                int score2 = rs.getInt("Score2");
                String date = rs.getString("Date");
                String result = "";
                if (teamId1 == teamId2) {
                    result = "Tie";
                } else if (score1 > score2) {
                    result = "Win";
                } else {
                    result = "Loss";
                }
                String team1 = "";
                String team2 = "";
                String location1 = "";
                String location2 = "";
                String nickname1 = "";
                String nickname2 = "";
                String sql2 = "SELECT * FROM Team WHERE TeamId = ?";
                PreparedStatement ps2 = this.connection.prepareStatement(sql2);
                ps2.setInt(1, teamId1);
                ResultSet rs2 = ps2.executeQuery();
                while (rs2.next()) {
                    location1 = rs2.getString("Location");
                    nickname1 = rs2.getString("Nickname");
                }
                ps2.setInt(1, teamId2);
                rs2 = ps2.executeQuery();
                while (rs2.next()) {
                    location2 = rs2.getString("Location");
                    nickname2 = rs2.getString("Nickname");
                }
                System.out.println("Team1: " + location1 + " " + nickname1 + " Score: " + score1 + " Team2: " + location2 + " " + nickname2 + " Score: " + score2 + " Result: " + result);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        //scanner.close();
    }

    public void viewAllResultsOnDate(){
        Scanner scanner = new Scanner(System.in);
        // Implementation for viewing all results on a given date
        System.out.print("Enter Date (yyyy-mm-dd): ");
        String Date = scanner.next();

        try{
            //View all results on a given date. Display the Team name, nicknames, location, and scores for the teams involved. Clearly indicate the winner.
            String sql = "SELECT * FROM Game WHERE Date = ?";
            PreparedStatement ps = this.connection.prepareStatement(sql);
            ps.setString(1, Date);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int teamId1 = rs.getInt("TeamId1");
                int teamId2 = rs.getInt("TeamId2");
                int score1 = rs.getInt("Score1");
                int score2 = rs.getInt("Score2");
                String date = rs.getString("Date");
                String result = "";
                if (teamId1 == teamId2) {
                    result = "Tie";
                } else if (score1 > score2) {
                    result = "Win";
                } else {
                    result = "Loss";
                }
                String team1 = "";
                String team2 = "";
                String location1 = "";
                String location2 = "";
                String nickname1 = "";
                String nickname2 = "";
                String sql2 = "SELECT * FROM Team WHERE TeamId = ?";
                PreparedStatement ps2 = this.connection.prepareStatement(sql2);
                ps2.setInt(1, teamId1);
                ResultSet rs2 = ps2.executeQuery();
                while (rs2.next()) {
                    location1 = rs2.getString("Location");
                    nickname1 = rs2.getString("Nickname");
                }
                ps2.setInt(1, teamId2);
                rs2 = ps2.executeQuery();
                while (rs2.next()) {
                    location2 = rs2.getString("Location");
                    nickname2 = rs2.getString("Nickname");
                }
                System.out.println("Team1: " + location1 + " " + nickname1 + " Score: " + score1 + " Team2: " + location2 + " " + nickname2 + " Score: " + score2 + " Result: " + result);
            }
        }catch (SQLException e) {
            e.printStackTrace();
        }
        //scanner.close();
    }
    
}