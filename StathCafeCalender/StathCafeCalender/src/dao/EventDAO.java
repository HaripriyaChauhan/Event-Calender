package dao;
import model.Event;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EventDAO{
    public void addEvent(Event e, int userId) throws SQLException{
    String sql= "INSERT INTO events(description, event_date, created_by) VALUES(?,?,?)";
   try( PreparedStatement stmt= DBConnection.getConnection().prepareStatement(sql)){
    stmt.setString(1, e.getDescription());
    stmt.setDate(2, Date.valueOf(e.getEventDate()));
    stmt.setInt(3, userId);
    stmt.executeUpdate();
}
    }
public void updateEvent(Event e) throws SQLException{
    String sql= "UPDATE events SET description=?, event_date=? WHERE event_id=?";
   try( PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)){
    stmt.setString(1, e.getDescription());
    stmt.setDate(2, Date.valueOf(e.getEventDate()));
    stmt.setInt(3, e.getEventId());
    stmt.executeUpdate();
}
}
public void deleteEvent(int eventId) throws SQLException{
    String sql= "DELETE FROM events WHERE event_id=?";
    try(PreparedStatement stmt = DBConnection.getConnection().prepareStatement(sql)){
    stmt.setInt(1,eventId);

    stmt.executeUpdate();
}
}
public List<Event>getAllEvents() throws SQLException{
    List<Event> list=new ArrayList<>();
    String sql= "SELECT* FROM events";
    ResultSet rs = DBConnection.getConnection().prepareStatement(sql).executeQuery();
    while(rs.next()){
        list.add(new Event(
        rs.getInt("event_id"),
                rs.getString("description"),
                rs.getDate("event_date").toLocalDate()
                
        ));
}
return list;



}
}
