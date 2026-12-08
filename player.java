import java.sql.*;

public class player {
    public static void main(String[] args) throws SQLException {
        String Username = "camercad"; // Change to your own username
        String mysqlPassword = "quitu9uX"; // Change to your own mysql Password

        // Connect to the database
        jdbc_db myDB = new jdbc_db();
        myDB.connect(Username, mysqlPassword);
        myDB.initDatabase();

        StringBuilder builder = new StringBuilder();
        String query1 = "SELECT * from Player";
        builder.append("<br>Table Player before:" + myDB.query(query1) + "<br>");

        int playerId, teamId;
        String name, position;

        String query = "SELECT IFNULL(MAX(PlayerId), 0) AS max FROM Player";
        ResultSet result = myDB.rawQuery(query);
        playerId = 1;
        if (result.next())
            playerId += result.getInt("max");

        teamId = Integer.parseInt(args[0]);
        name = args[1];
        position = args[2];

        String q = "SELECT * FROM Team WHERE TeamId = " + teamId;
        try {
            ResultSet resultSet = myDB.rawQuery(q);
            if (!resultSet.next()) {
                System.out.println("Error: Team not found in the database.");
                return;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // check if the player already exist
        q = "SELECT * FROM Player WHERE Name = '" + name + "'";
        try {
            ResultSet rs = myDB.rawQuery(q);
            if (rs.next()) {
                System.out.println("Error: Player already exists in the database.");
                return;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        myDB.insert("Player", playerId + ", " + teamId + ", '" + name + "', '" + position + "'");

        builder.append("<br><br><br>Table Player after:" + myDB.query(query1));
        System.out.println(builder.toString());

        System.out.println("Player inserted");

        myDB.disConnect();
    }
}