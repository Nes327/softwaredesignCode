package services;

import java.util.ArrayList;
import java.util.List;
import models.Assignment;

public class AssignmentService 
{
    private List<Assignment> assignments = new ArrayList<Assignment>();

    public void addAssignment(Assignment a) 
    {
        if (findById(a.getAssignmentId()) == null) 
        {
            assignments.add(a);
        } else {
            System.out.println("Assignment with id " + a.getAssignmentId() + " already exists.");
        }
    }

    public Assignment findById(String id)
    {
        for (Assignment a : assignments) 
        {
            if (a.getAssignmentId().equals(id)) 
            {
                return a;
            }
        }
        return null;
    }

    public boolean removeAssignment(String id) 
    {
        Assignment a = findById(id);
        if (a != null) 
        {
            return assignments.remove(a);
        }
        return false;
    }

    public List<Assignment> getAll() 
    {
        return assignments;
    }

    public void listAssignments() 
    {
        System.out.println("Assignments:");
        for (Assignment a : assignments) 
        {
            a.showAssignment();
        }
        if (assignments.isEmpty()) 
        {
            System.out.println("(none)");
        }
    }

    public List<Assignment> listByGroup(String groupId) 
    {
        List<Assignment> result = new ArrayList<Assignment>();
        for (Assignment a : assignments) 
        {
            if (groupId != null && groupId.equals(a.getGroupId()))
            {
                result.add(a);
            }
        }
        return result;
    }
}

