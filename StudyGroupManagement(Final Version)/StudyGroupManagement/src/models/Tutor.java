package models;

public class Tutor extends User 
{
    public Tutor(String id, String name, String email) 
    {
        super(id, name, email);
    }
    
    @Override
    public String getRole() 
    { 
    	return "Tutor";
    }
}
