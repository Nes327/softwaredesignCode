package app;

import models.Assignment;
import models.Feedback;
import models.Session;
import models.Student;
import models.StudyGroup;
import models.Tutor;
import models.User;
import services.AssignmentService;
import services.FeedbackService;
import services.ReportService;
import services.SessionService;
import services.StudyGroupService;
import services.UserService;
import utils.InputHelper;

public class Main 
{
    private final UserService userService = new UserService();
    private final StudyGroupService groupService = new StudyGroupService();
    private final SessionService sessionService = new SessionService();
    private final AssignmentService assignmentService = new AssignmentService();
    private final FeedbackService feedbackService = new FeedbackService();
    private final ReportService reportService = new ReportService();
    private final InputHelper ih = new InputHelper();

    public static void main(String[] args) 
    {
        Main program = new Main();   
        program.run();               
    }

    private void run() 
    {
        seedSampleData();
        System.out.println("=== Study Group Management System ===");
        
        boolean running = true;
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1) List Users");
            System.out.println("2) Add Student");
            System.out.println("3) Add Tutor");
            System.out.println("4) Create Study Group");
            System.out.println("5) Add Member to Group");
            System.out.println("6) Create Session");
            System.out.println("7) Join Session");
            System.out.println("8) Post Assignment");
            System.out.println("9) Add Feedback");
            System.out.println("10) Generate Report");
            System.out.println("11) Update User Profile");
            System.out.println("12) Reschedule Session");
            System.out.println("13) Cancel Session");
            System.out.println("14) View Study Group Details");
            System.out.println("15) Remove User");
            System.out.println("0) Exit");

            int choice = ih.promptInt("Choose");
            switch (choice) 
            {
                case 1:
                    userService.listUsers();
                    break;
                case 2:
                    addStudent();
                    break;
                case 3:
                    addTutor();
                    break;
                case 4:
                    createGroup();
                    break;
                case 5:
                    addMemberToGroup();
                    break;
                case 6:
                    createSession();
                    break;
                case 7:
                    joinSession();
                    break;
                case 8:
                    postAssignment();
                    break;
                case 9:
                    addFeedback();
                    break;
                case 10:
                    reportService.generateReport(userService, groupService, sessionService, assignmentService, feedbackService);
                    break;
                case 11:
                    updateUser();
                    break;
                case 12:
                    rescheduleSession();
                    break;
                case 13:
                    cancelSession();
                    break;
                case 14:
                    viewGroupDetails();
                    break;
                case 15:
                    removeUser();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
                    break;
            }
        }
        
        System.out.println("Goodbye.");
    }

    private void seedSampleData() 
    {
        Student s1 = new Student("S001", "Alice", "alice@email.com");
        Student s2 = new Student("S002", "Bob", "bob@email.com");
        Tutor t1 = new Tutor("T001", "Dr. Smith", "smith@email.com");
        userService.addUser(s1);
        userService.addUser(s2);
        userService.addUser(t1);

        StudyGroup g1 = new StudyGroup("G001", "OOP Study Group");
        g1.addMember(s1);
        g1.addMember(s2);
        groupService.addGroup(g1);

        Session session1 = new Session("SE001", "OOP Basics", "2025-08-25 10:00");
        session1.addParticipant(s1);
        session1.addParticipant(s2);
        sessionService.addSession(session1);

        // Assignment linked to group
        Assignment a = new Assignment("AS001", "Java Homework", "Complete OOP exercises", "G001");
        assignmentService.addAssignment(a);

        // Feedback linked to group
        Feedback f1 = new Feedback("F001", s1.getId(), "Great session!", "G001", null);
        feedbackService.addFeedback(f1);
    }

    private void addStudent() 
    {
        String id = ih.prompt("Student ID");
        String name = ih.prompt("Name");
        String email = ih.prompt("Email");
        userService.addUser(new Student(id, name, email));
    }

    private void addTutor() 
    {
        String id = ih.prompt("Tutor ID");
        String name = ih.prompt("Name");
        String email = ih.prompt("Email");
        userService.addUser(new Tutor(id, name, email));
    }

    private void createGroup() 
    {
        String id = ih.prompt("Group ID");
        String name = ih.prompt("Group Name");
        groupService.addGroup(new StudyGroup(id, name));
    }

    private void addMemberToGroup()
    {
        String groupId = ih.prompt("Group ID");
        String studentId = ih.prompt("Student ID");
        
        User u = userService.findUserById(studentId);
        if (u != null && u instanceof Student)
        {
            Student s = (Student) u;
            boolean ok = groupService.addMember(groupId, s);
            if (ok)
            {
                System.out.println("Added.");
            }
            else
            {
                System.out.println("Group not found.");
            }
        }
        else
        {
            System.out.println("Student not found.");
        }
    }

    private void createSession() 
    {
        String id = ih.prompt("Session ID");
        String topic = ih.prompt("Topic");
        String time = ih.prompt("Schedule (YYYY-MM-DD HH:MM)");
        sessionService.addSession(new Session(id, topic, time));
    }

    private void joinSession() 
    {
        String sessionId = ih.prompt("Session ID");
        String studentId = ih.prompt("Student ID");
        User u = userService.findUserById(studentId);
        if (u instanceof Student) 
        {
            Student s = (Student) u;
            boolean ok = sessionService.addParticipant(sessionId, s);
            System.out.println(ok ? "Joined." : "Session not found.");
        } else {
            System.out.println("Student not found.");
        }
    }

    private void postAssignment() 
    {
        String id = ih.prompt("Assignment ID");
        String title = ih.prompt("Title");
        String desc = ih.prompt("Description");
        String groupId = ih.prompt("Group ID");
        assignmentService.addAssignment(new Assignment(id, title, desc, groupId));
    }

    private void addFeedback() 
    {
        String id = ih.prompt("Feedback ID");
        String userId = ih.prompt("Your User ID");
        String msg = ih.prompt("Message");
        String groupId = ih.prompt("Group ID (optional, press Enter to skip)");
        String sessionId = ih.prompt("Session ID (optional, press Enter to skip)");
        if (groupId == null || groupId.trim().isEmpty()) 
        {
            groupId = null;
        }
        if (sessionId == null || sessionId.trim().isEmpty()) 
        {
            sessionId = null;
        }
        feedbackService.addFeedback(new Feedback(id, userId, msg, groupId, sessionId));
    }

    private void updateUser() 
    {
        String id = ih.prompt("User ID to update");
        User u = userService.findUserById(id);
        if (u == null) 
        {
            System.out.println("User not found.");
            return;
        }
        String name = ih.prompt("New Name");
        String email = ih.prompt("New Email");
        boolean ok = userService.updateUser(id, name, email);
        
        System.out.println(ok ? "Updated." : "Update failed.");
    }

    private void rescheduleSession() 
    {
        String sessionId = ih.prompt("Session ID");
        String newTime = ih.prompt("New Schedule (YYYY-MM-DD HH:MM)");
        boolean ok = sessionService.reschedule(sessionId, newTime);
        System.out.println(ok ? "Rescheduled." : "Session not found.");
    }

    private void cancelSession() 
    {
        String sessionId = ih.prompt("Session ID");
        boolean ok = sessionService.cancel(sessionId);
        System.out.println(ok ? "Cancelled." : "Session not found.");
    }

    private void viewGroupDetails() 
    {
        String groupId = ih.prompt("Group ID");
        StudyGroup g = groupService.findById(groupId);
        if (g == null) 
        {
            System.out.println("Group not found.");
            return;
        }
        
        System.out.println("Group: " + g.getGroupId() + " - " + g.getGroupName());
        System.out.println("Members:");
        if (g.getMembers() == null || g.getMembers().isEmpty()) 
        {
            System.out.println("  (none)");
        } else {
            for (User m : g.getMembers()) 
            {
                System.out.println("  - " + m.getId() + " " + m.getName() + " (" + m.getClass().getSimpleName() + ")");
            }
        }

        java.util.List<Assignment> groupAssignments = assignmentService.listByGroup(groupId);
        System.out.println("Assignments:");
        if (groupAssignments.isEmpty()) 
        {
            System.out.println("  (none)");
        } else {
            for (Assignment a : groupAssignments) 
            {
                System.out.println("  - " + a.getAssignmentId() + " " + a.getTitle());
            }
        }

        java.util.List<Feedback> groupFeedback = feedbackService.listByGroup(groupId);
        System.out.println("Feedback:");
        if (groupFeedback.isEmpty()) 
        {
            System.out.println("  (none)");
        } else {
            for (Feedback fb : groupFeedback) 
            {
                System.out.println("  - " + fb.getUserId() + ": " + fb.getMessage());
            }
        }
    }

    private void removeUser() 
    {
        String id = ih.prompt("User ID to remove");
        boolean ok = userService.removeUser(id);
        System.out.println(ok ? "Removed." : "User not found.");
    }
}
