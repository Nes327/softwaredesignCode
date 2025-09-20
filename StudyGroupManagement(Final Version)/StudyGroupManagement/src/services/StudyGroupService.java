package services;

import java.util.ArrayList;
import java.util.List;
import models.Student;
import models.StudyGroup;

public class StudyGroupService 
{
    private List<StudyGroup> groups = new ArrayList<StudyGroup>();

    public void addGroup(StudyGroup g) 
    {
        if (findGroupById(g.getGroupId()) == null) 
        {
            groups.add(g);
        } else {
            System.out.println("Group with id " + g.getGroupId() + " already exists.");
        }
    }

    public StudyGroup findGroupById(String id) 
    {
        for (StudyGroup g : groups) 
        {
            if (g.getGroupId().equals(id)) 
            {
                return g;
            }
        }
        return null;
    }

    public StudyGroup findById(String id) 
    {
        return findGroupById(id);
    }

    public boolean removeGroup(String id) 
    {
        StudyGroup g = findGroupById(id);
        
        if (g != null) 
        {
            return groups.remove(g);
        }
        return false;
    }

    public boolean renameGroup(String id, String newName) 
    {
        StudyGroup g = findGroupById(id);
        
        if (g != null) 
        {
            g.setGroupName(newName);
            return true;
        }
        return false;
    }

    public boolean addMember(String groupId, Student s) 
    {
        StudyGroup g = findGroupById(groupId);
        if (g != null) 
        {
            g.addMember(s);
            return true;
        }
        return false;
    }

    public List<StudyGroup> getAll() 
    {
        return groups;
    }

    public void listGroups() 
    {
        System.out.println("Study Groups:");
        for (StudyGroup g : groups) 
        {
            g.showGroup();
        }
        if (groups.isEmpty()) 
        {
            System.out.println("(none)");
        }
    }
}
