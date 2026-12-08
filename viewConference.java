import java.sql.SQLException;

public class viewConference {
    public static void main(String[] args) throws SQLException {
        String Username = "camercad"; // Change to your own username
        String mysqlPassword = "quitu9uX"; // Change to your own mysql Password

        // Connect to the database
        jdbc_db myDB = new jdbc_db();
        myDB.connect(Username, mysqlPassword);
        myDB.initDatabase();

        StringBuilder builder = new StringBuilder();
        String query1 = "SELECT T.TeamId, T.Location, T.Nickname, T.Conference, T.Division, COALESCE(SUM(" +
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

        builder.append("<br><br><br>View All Teams by Conference " + myDB.query(query1));
        System.out.println(builder.toString());

        myDB.disConnect();
    }
}