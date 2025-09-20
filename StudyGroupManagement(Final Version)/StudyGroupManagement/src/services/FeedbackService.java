package services;

import java.util.ArrayList;
import java.util.List;
import models.Feedback;

public class FeedbackService 
{
    private List<Feedback> feedbacks = new ArrayList<Feedback>();

    public void addFeedback(Feedback f) 
    {
        if (findById(f.getFeedbackId()) == null) 
        {
            feedbacks.add(f);
        } else {
            System.out.println("Feedback with id " + f.getFeedbackId() + " already exists.");
        }
    }

    public Feedback findById(String id) 
    {
        for (Feedback f : feedbacks) 
        {
            if (f.getFeedbackId().equals(id)) 
            {
                return f;
            }
        }
        return null;
    }

    public boolean removeFeedback(String id) 
    {
        Feedback f = findById(id);
        if (f != null) 
        {
            return feedbacks.remove(f);
        }
        return false;
    }

    public List<Feedback> getAll() 
    {
        return feedbacks;
    }

    public void listFeedbacks()
    {
        System.out.println("Feedback:");
        for (Feedback f : feedbacks) 
        {
            f.showFeedback();
        }
        if (feedbacks.isEmpty()) 
        {
            System.out.println("(none)");
        }
    }

    
    public List<Feedback> listByGroup(String groupId) 
    {
        List<Feedback> result = new ArrayList<Feedback>();
        if (groupId == null) 
        {
            return result;
        }
        for (Feedback f : feedbacks) {
            if (groupId.equals(f.getGroupId())) 
            {
                result.add(f);
            }
        }
        return result;
    }

    // feedback for a specific session (optional)
    public List<Feedback> listBySession(String sessionId) 
    {
        List<Feedback> result = new ArrayList<Feedback>();
        if (sessionId == null) 
        {
            return result;
        }
        for (Feedback f : feedbacks) 
        {
            if (sessionId.equals(f.getSessionId())) {
                result.add(f);
            }
        }
        return result;
    }
}

