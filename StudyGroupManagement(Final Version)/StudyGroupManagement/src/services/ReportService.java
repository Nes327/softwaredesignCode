package services;

public class ReportService 
{

    public void generateReport(UserService userService,
                               StudyGroupService groupService,
                               SessionService sessionService,
                               AssignmentService assignmentService,
                               FeedbackService feedbackService) 
    {
        System.out.println("========================================");
        System.out.println("         Study Group Activity Report     ");
        System.out.println("========================================");

        userService.listUsers();
        System.out.println("----------------------------------------");
        
        groupService.listGroups();
        System.out.println("----------------------------------------");
        
        sessionService.listSessions();
        System.out.println("----------------------------------------");
        
        assignmentService.listAssignments();
        System.out.println("----------------------------------------");
        
        feedbackService.listFeedbacks();
        System.out.println("========================================");
        System.out.println("Totals: Users=" + userService.getAll().size()
                + ", Groups=" + groupService.getAll().size()
                + ", Sessions=" + sessionService.getAll().size()
                + ", Assignments=" + assignmentService.getAll().size()
                + ", Feedback=" + feedbackService.getAll().size());
    }
}
