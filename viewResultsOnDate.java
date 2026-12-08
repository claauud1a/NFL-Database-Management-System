import java.sql.SQLException;

public class viewResultsOnDate {

    public static void main(String[] args) throws SQLException {
        String Username = "camercad"; // Change to your own username
        String mysqlPassword = "quitu9uX"; // Change to your own mysql Password

        // Connect to the database
        jdbc_db myDB = new jdbc_db();
        myDB.connect(Username, mysqlPassword);
        myDB.initDatabase();

        // Read command line arguments
        String gameDate = args[0];

        StringBuilder builder = new StringBuilder();
        String query = "SELECT " +
                "G.Date, " +
                "T1.Location AS Team1Location, " +
                "T1.Nickname AS Team1Nickname, " +
                "T2.Location AS Team2Location, " +
                "T2.Nickname AS Team2Nickname, " +
                "G.Score1, " +
                "G.Score2, " +
                "CASE " +
                "  WHEN G.Score1 > G.Score2 THEN T1.Nickname " +
                "  WHEN G.Score2 > G.Score1 THEN T2.Nickname " +
                "  ELSE 'Draw' " +
                "END AS Winner " +
                "FROM Game G " +
                "JOIN Team T1 ON G.TeamId1 = T1.TeamId " +
                "JOIN Team T2 ON G.TeamId2 = T2.TeamId " +
                "WHERE G.Date =  '" + gameDate + "' " +
                "ORDER BY G.GameId ASC"; // Order by GameId

        builder.append("<br><br><br>View All Results on Date " + myDB.query(query));
        System.out.println(builder.toString());
    }
}