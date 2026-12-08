import java.sql.SQLException;

public class viewAllPlayersByPosition {
    public static void main(String[] args) throws SQLException {
        String Username = "camercad"; // Change to your own username
        String mysqlPassword = "quitu9uX"; // Change to your own mysql Password

        // Connect to the database
        jdbc_db myDB = new jdbc_db();
        myDB.connect(Username, mysqlPassword);
        myDB.initDatabase();

        String position = args[0];

        StringBuilder builder = new StringBuilder();
        String query1 = "SELECT * from Player WHERE Position = '" + position + "'";
        builder.append("<br><br><br>All Players by Position [" + position + "]: " + myDB.query(query1));
        System.out.println(builder.toString());

        myDB.disConnect();
    }
}