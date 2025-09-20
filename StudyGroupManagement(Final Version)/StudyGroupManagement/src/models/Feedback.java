package models;

public class Feedback 
{
    private String feedbackId;
    private String userId;
    private String message;
    private String groupId;    
    private String sessionId;  

    public Feedback(String feedbackId, String userId, String message) 
    {
        this.feedbackId = feedbackId;
        this.userId = userId;
        this.message = message;
    }

    public Feedback(String feedbackId, String userId, String message, String groupId, String sessionId) 
    {
        this.feedbackId = feedbackId;
        this.userId = userId;
        this.message = message;
        this.groupId = groupId;
        this.sessionId = sessionId;
    }

    public String getFeedbackId()
    { 
    	return feedbackId;
    }
    
    public String getUserId()
    { 
    	return userId;
    }
    
    public String getMessage() 
    { 
    	return message;
    }
    
    public void setMessage(String message)
    { 
    	this.message = message;
    }

    public String getGroupId() 
    { 
    	return groupId;
    }
    
    public void setGroupId(String groupId) 
    { 
    	this.groupId = groupId; 
    }

    public String getSessionId() 
    {
    	return sessionId;
    }
    
    public void setSessionId(String sessionId) 
    { 
    	this.sessionId = sessionId; 
    }

    public void showFeedback() 
    {
        if (groupId != null && !groupId.trim().isEmpty()) 
        {
            System.out.println("Feedback " + feedbackId + " by " + userId + " (Group " + groupId + "): " + message);
        } else if (sessionId != null && !sessionId.trim().isEmpty()) 
        {
            System.out.println("Feedback " + feedbackId + " by " + userId + " (Session " + sessionId + "): " + message);
        } else {
            System.out.println("Feedback " + feedbackId + " by " + userId + ": " + message);
        }
    }

}
