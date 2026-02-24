public class Course {
    private String name;
    private int credits;
    private String instructor;
    public Course(String name, int credits, String instructor){
        this.name = name;
        this.credits = credits;
        this.instructor = instructor;
    }
    public String getName(){
        return name;
    }
    public String getInstructor(){
        return instructor;
    }public int getCredits(){
        return credits;
    }
    @Override
    public String toString() {
        return "{name='" + name + "', instructor='" + instructor + "', credits=" + credits + "}";
    }
}

