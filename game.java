import java.sql.*;

public class game {
   public static void main(String[] args) throws SQLException {
      String Username = "camercad"; // Change to your own username
      String mysqlPassword = "quitu9uX"; // Change to your own mysql Password

      // Connect to the database
      jdbc_db myDB = new jdbc_db();
      myDB.connect(Username, mysqlPassword);
      myDB.initDatabase();

      StringBuilder builder = new StringBuilder();
      String query1 = "SELECT * from Game";
      builder.append("<br> Table Game before:" + myDB.query(query1) + "<br>");

      int gameId, teamId1, teamId2, score1, score2;
      String date;

      String query = "select IFNULL(max(GameId), 0) AS max FROM Game";
      ResultSet result = myDB.rawQuery(query);
      gameId = 1;
      if (result.next())
         gameId += result.getInt("max");

      teamId1 = Integer.parseInt(args[0]);
      teamId2 = Integer.parseInt(args[1]);
      score1 = Integer.parseInt(args[2]);
      score2 = Integer.parseInt(args[3]);
      date = args[4];

      String input = "'" + gameId + "', '" + teamId1 + "', '" + teamId2 + "', '" + score1 + "', '" + score2 + "', '"
            + date + "'";
      myDB.insert("Game", input); // insert new game

      builder.append("<br><br><br> Table Game after:" + myDB.query(query1));
      System.out.println(builder.toString());

      System.out.println("Game inserted");

      myDB.disConnect();
   }
}
