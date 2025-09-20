package models;

public class Assignment 
{
    private String assignmentId;
    private String title;
    private String description;
    private String groupId;   

    public Assignment(String assignmentId, String title, String description) 
    {
        this.assignmentId = assignmentId;
        this.title = title;
        this.description = description;
    }

    
    public Assignment(String assignmentId, String title, String description, String groupId) 
    {
        this.assignmentId = assignmentId;
        this.title = title;
        this.description = description;
        this.groupId = groupId;
    }

    public String getAssignmentId() 
    {
    	return assignmentId; 
    }
    
    public String getTitle() 
    { 
    	return title;
    }
    
    public void setTitle(String title) 
    { 
    	this.title = title; 
    }
    
    public String getDescription() 
    { 
    	return description; 
    }
    
    public void setDescription(String description)
    { 
    	this.description = description; 
    }

    
    public String getGroupId()
    { 
    	return groupId;
    }
    
    public void setGroupId(String groupId) 
    { 
    	this.groupId = groupId;
    }

    public void showAssignment() 
    {
        if (groupId != null) 
        {
            System.out.println("Assignment " + assignmentId + " - " + title + ": " + description + " (Group: " + groupId + ")");
        } else {
            System.out.println("Assignment " + assignmentId + " - " + title + ": " + description);
        }
    }

}
