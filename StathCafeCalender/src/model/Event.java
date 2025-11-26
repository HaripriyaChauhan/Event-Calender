package model;

import java.time.LocalDate;

public class Event{
    private int eventId;
    private String description;
    private LocalDate eventDate;
    
    public Event( int eventId, String description, LocalDate eventDate){
        this.eventId= eventId;
        this.description= description;
        this.eventDate= eventDate;
    }
    public int getEventId(){return eventId;}
    public String getDescription(){return description;}
    public LocalDate getEventDate(){return eventDate;}
    }
