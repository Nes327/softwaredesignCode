package services;

import java.util.ArrayList;
import java.util.List;
import models.Session;
import models.Student;

public class SessionService 
{
    private List<Session> sessions = new ArrayList<Session>();

    public void addSession(Session s) 
    {
        if (findSessionById(s.getSessionId()) == null)
        {
            sessions.add(s);
        } else {
            System.out.println("Session with id " + s.getSessionId() + " already exists.");
        }
    }

    public Session findSessionById(String id) 
    {
        for (Session s : sessions) 
        {
            if (s.getSessionId().equals(id)) 
            {
                return s;
            }
        }
        return null;
    }

    public boolean removeSession(String id)
    {
        Session s = findSessionById(id);
        if (s != null) 
        {
            return sessions.remove(s);
        }
        return false;
    }

    public boolean reschedule(String id, String newSchedule) 
    {
        Session s = findSessionById(id);
        if (s != null) 
        {
            s.setSchedule(newSchedule);
            return true;
        }
        return false;
    }

    public boolean cancel(String id) 
    {
        Session s = findSessionById(id);
        if (s != null) 
        {
            s.setCancelled(true);
            return true;
        }
        return false;
    }

    public boolean addParticipant(String sessionId, Student st)
    {
        Session s = findSessionById(sessionId);
        
        if (s != null && !s.isCancelled()) 
        {
            s.addParticipant(st);
            return true;
        }
        return false;
    }

    public List<Session> getAll() 
    {
        return sessions;
    }

    public void listSessions() 
    {
        System.out.println("Sessions:");
        for (Session s : sessions) 
        {
            s.showSession();
        }
        if (sessions.isEmpty()) 
        {
            System.out.println("(none)");
        }
    }
}
