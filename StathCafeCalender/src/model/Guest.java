package model;

public class Guest{
    private String username;
    private String email;
    
    public Guest( String username, String email){
        this.username= username;
        this.email=email;
    }
    public String getUsername(){ return username;}
    public String getEmail(){return email;}
}

