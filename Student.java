public class Student {
    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    public Student(String name, String id, String major) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        if (major == null || major.trim().isEmpty()) {
            throw new IllegalArgumentException("Major cannot be empty.");
        }
        this.name = name.trim();
        this.id = id.trim();
        this.major = major.trim();
        this.gpa = 0.0;
        this.credits = 0;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be empty.");
        }
        this.id = id.trim();
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        if (major == null || major.trim().isEmpty()) {
            throw new IllegalArgumentException("Major cannot be empty.");
        }
        this.major = major.trim();
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        updateGPA(gpa);
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative.");
        }
        this.credits = credits;
    }

    public void addCredits(int c) {
        if (c < 0) {
            throw new IllegalArgumentException("Added credits cannot be negative.");
        }
        this.credits += c;
    }

    public void updateGPA(double newGPA) {
        if (newGPA < 0.0 || newGPA > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }
        this.gpa = newGPA;
    }

    public boolean isHonors() {
        return this.gpa >= 3.5;
    }

    @Override
    public String toString() {
        return String.format(
            "Student{id='%s', name='%s', major='%s', gpa=%.2f, credits=%d, honors=%b}",
            id, name, major, gpa, credits, isHonors()
        );
    }
}
