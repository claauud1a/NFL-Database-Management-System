import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class viewGamesByTeam {
    public static void main(String[] args) throws SQLException {
        String Username = "camercad"; // Change to your own username
        String mysqlPassword = "quitu9uX"; // Change to your own mysql Password

        // Connect to the database
        jdbc_db myDB = new jdbc_db();
        myDB.connect(Username, mysqlPassword);
        myDB.initDatabase();

        int teamId = Integer.parseInt(args[0]);

        StringBuilder builder = new StringBuilder();
        String query = "SELECT " +
                "T1.Location AS TeamLocation, " +
                "T1.Nickname AS TeamNickname, " +
                "G.GameId, " +
                "G.Score1, " +
                "G.Score2, " +
                "T2.Location AS OpponentLocation, " +
                "T2.Nickname AS OpponentNickname, " +
                "CASE " +
                "  WHEN G.TeamId1 = ? AND G.Score1 > G.Score2 THEN 'Won' " +
                "  WHEN G.TeamId2 = ? AND G.Score2 > G.Score1 THEN 'Won' " +
                "  ELSE 'Lost' " +
                "END AS Result " +
                "FROM Game G " +
                "JOIN Team T1 ON G.TeamId1 = T1.TeamId OR G.TeamId2 = T1.TeamId " +
                "JOIN Team T2 ON (G.TeamId1 = T2.TeamId OR G.TeamId2 = T2.TeamId) AND T1.TeamId != T2.TeamId " +
                "WHERE (T1.TeamId = ? OR T2.TeamId = ?) " +
                "ORDER BY G.GameId ASC";

        try (PreparedStatement ps = myDB.getConnection().prepareStatement(query)) {
            ps.setInt(1, teamId);
            ps.setInt(2, teamId);
            ps.setInt(3, teamId);
            ps.setInt(4, teamId);

            try (ResultSet rs = ps.executeQuery()) {
                builder.append("<br><br><br>View All Games by TeamId: <br>");

                while (rs.next()) {
                    builder.append("GameId: " + rs.getInt("GameId") +
                            ", Team Location: " + rs.getString("TeamLocation") +
                            ", Team Nickname: " + rs.getString("TeamNickname") +
                            ", Opponent Location: " + rs.getString("OpponentLocation") +
                            ", Opponent Nickname: " + rs.getString("OpponentNickname") +
                            ", Score: " + rs.getInt("Score1") + " - " +
                            rs.getInt("Score2") +
                            ", Result: " + rs.getString("Result") +
                            "<br>");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error executing query: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println(builder.toString());
        myDB.disConnect();
    }
}