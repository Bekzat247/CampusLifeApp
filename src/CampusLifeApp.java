import java.util.ArrayList;

class CampusLifeApp {
    public static void main(String[] args){
        ArrayList<Course> courses = new ArrayList<>();
        Course c1 = new Course("OOP", 8, "Ms.Azhar");
        courses.add(c1);
        Course c2 = new Course("JAVA", 12, "Mr.Aman");
        courses.add(c2);
        Course c3 = new Course("C++", 14, "Mr.Li");
        courses.add(c3);

        ArrayList<AssignmentTask> tasks = new ArrayList<>();
        AssignmentTask t1 = new AssignmentTask("Create new object system", 24, 5, false , c1);
        AssignmentTask t2 = new AssignmentTask("Integrate new technologies to the website", 12, 6, false, c3);
        AssignmentTask t3 = new AssignmentTask("Create new database", 24, 7, true, c2);
        AssignmentTask t4 = new AssignmentTask("Optimise a complicated codeline ", 8, 4, true, c2);
        AssignmentTask t5 = new AssignmentTask("Develop new project", 6, 2, false, c3);
        AssignmentTask t6 = new AssignmentTask("Modify a sorting system on the main list of arrays", 48, 9, false, c1);
        tasks.add(t1);
        tasks.add(t2);
        tasks.add(t3);
        tasks.add(t4);
        tasks.add(t5);
        tasks.add(t6);

        ArrayList<StudySession> sessions = new ArrayList<>();
        StudySession s1 = new StudySession(c1, 67);
        StudySession s2 = new StudySession(c2, 21);
        StudySession s3 = new StudySession(c3, 99);
        StudySession s4 = new StudySession(c1, 56);

        sessions.add(s1);
        sessions.add(s2);
        sessions.add(s3);
        sessions.add(s4);

        System.out.println();
        System.out.println("------------------------------------------");

        System.out.println();

        System.out.println("ALL COURSES : ");
        for (int i = 0 ; i < courses.size(); i++){
            System.out.println("Course number №" + i + " = " + courses.get(i));
        }

        System.out.println();
        System.out.println("------------------------------------------");

        System.out.println();



        System.out.println("ALL ASSIGNMENTS : ");
        for (AssignmentTask t : tasks) {
            if (t.isUrgent()) {
                System.out.println("|URGENT| " + t);
                System.out.println();
            } else {
                System.out.println(t);
                System.out.println();
            }
        }

        System.out.println();
        System.out.println("------------------------------------------");

        System.out.println();

        int remainingHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) {
                remainingHours += t.getEstimatedHours();
            }
        }
        System.out.println("Total hours remaining: " + remainingHours);


        System.out.println();
        System.out.println("------------------------------------------");

        System.out.println();


        for (Course c : courses) {
            double totalCourseHours = 0;
            for (StudySession s : sessions) {
                if (s.getCourse().equals(c)) {
                    totalCourseHours += s.hours();
                }
            }
            System.out.println("Total study time for " + c.getName() + " : " + totalCourseHours + " hours");
            System.out.println();
        }


        System.out.println();
        System.out.println("------------------------------------------");
        System.out.println();


        t1.markCompleted();
        System.out.println("Assignment :'"+ t1.getTitle() + "' is done!!!");

        remainingHours = 0;
        for (AssignmentTask t : tasks) {
            if (!t.isCompleted()) remainingHours += t.getEstimatedHours();
        }
        System.out.println("New total hours remaining: " + remainingHours);

    }
}