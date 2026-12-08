import java.sql.*;

public class viewAllPlayers {

    // The main program that inserts a player
    public static void main(String[] args) throws SQLException {
        String Username = "camercad"; // Change to your own username
        String mysqlPassword = "quitu9uX"; // Change to your own mysql Password

        // Connect to the database
        jdbc_db myDB = new jdbc_db();
        myDB.connect(Username, mysqlPassword);
        myDB.initDatabase();

        int teamId = Integer.parseInt(args[0]);

        StringBuilder builder = new StringBuilder();
        String query1 = "SELECT * from Player WHERE TeamId = " + teamId;
        builder.append("<br><br><br>All Players in Team " + teamId + ": " + myDB.query(query1));
        System.out.println(builder.toString());

        myDB.disConnect();
    }
}