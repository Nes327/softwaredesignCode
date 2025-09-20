package models;

import java.util.ArrayList;
import java.util.List;

public class StudyGroup 
{
    private String groupId;
    private String groupName;
    private List<Student> members = new ArrayList<Student>();

    public StudyGroup(String groupId, String groupName) 
    {
        this.groupId = groupId;
        this.groupName = groupName;
    }

    public String getGroupId() 
    {
        return groupId;
    }

    public String getGroupName() 
    {
        return groupName;
    }

    public void setGroupName(String name) 
    {
        this.groupName = name;
    }

    public List<Student> getMembers() 
    {
        return members;
    }

    public void addMember(Student s) 
    {
        if (!members.contains(s)) 
        {
            members.add(s);
        }
    }

    public void removeMember(Student s) 
    {
        if (members.contains(s)) 
        {
            members.remove(s);
        }
    }

    public void showGroup() 
    {
        System.out.println("Group " + groupId + " - " + groupName + " (Members: " + members.size() + ")");
    }
}

