public class AssignmentTask {
    private String title;
    private int estimatedHours;
    private int daysUntilDue;
    private boolean completed;
    private Course course;
    public AssignmentTask(String title, int estimatedHours, int daysUntilDue, boolean completed, Course course){
        this.completed = completed;
        this.title = title;
        this.course = course;
        this.estimatedHours = estimatedHours;
        this.daysUntilDue = daysUntilDue;
        this.course = course;
    }

    public int getDaysUntilDue() {
        return daysUntilDue;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    public Course getCourse() {
        return course;
    }

    public String getTitle() {
        return title;
    }
    public void markCompleted() {
        this.completed = true;
    }
    public boolean isCompleted() {
        return completed;
    }
    public boolean isUrgent() {
        return (daysUntilDue <= 2 ? true : false) && !completed;
    }
    @Override
    public String toString() {
        return "AssignmentTask = {title='" + title + "', course='" + course.getName() +
                "', estHours=" + estimatedHours + ", dueIn=" + daysUntilDue +
                ", completed=" + completed + "}";
    }
}
