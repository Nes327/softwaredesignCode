package models;

import java.util.ArrayList;
import java.util.List;

public class Session 
{
    private String sessionId;
    private String topic;
    private String schedule; 
    private boolean cancelled = false;  
    private List<Student> participants = new ArrayList<>();

    public Session(String sessionId, String topic, String schedule) 
    {
        this.sessionId = sessionId;
        this.topic = topic;
        this.schedule = schedule;
    }

    public String getSessionId() 
    {
    	return sessionId;
    }
    
    public String getTopic() 
    { 
    	return topic;
    }
    
    public void setTopic(String topic) 
    { 
    	this.topic = topic;
    }
    
    public String getSchedule() 
    { 
    	return schedule;
    }
    
    public void setSchedule(String schedule) 
    { 
    	this.schedule = schedule;
    }
    
    public boolean isCancelled() 
    { 
    	return cancelled;
    }
    
    public void setCancelled(boolean cancelled) 
    { 
    	this.cancelled = cancelled;
    }

    public List<Student> getParticipants() 
    { 
    	return participants; 
    }

    public void addParticipant(Student s) 
    {
        if (!participants.contains(s)) participants.add(s);
    }

    public void removeParticipant(Student s) 
    {
        participants.remove(s);
    }

    public void showSession() 
    {
        String status = "";
        if (cancelled) 
        {
            status = " [CANCELLED]";
        }

        System.out.println("Session " + sessionId + " - " + topic + " @ " + schedule + " (Participants: " + participants.size() + ")" + status);
    }

}
