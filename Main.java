public class Main {

    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                if (top == null || arr[i].getGpa() > top.getGpa()) {
                    top = arr[i];
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null && arr[i].isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != null) {
                sum += arr[i].getCredits();
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Amina", "101", "SE");
        Student s2 = new Student("Dias", "102", "CS");
        Student s3 = new Student("Alina", "103", "IS");
        Student s4 = new Student("Timur", "104", "DS");
        Student s5 = new Student("Dana", "105", "Cyber");

        s1.updateGPA(3.8);
        s1.addCredits(30);

        s2.updateGPA(3.2);
        s2.addCredits(24);

        s3.updateGPA(3.9);
        s3.addCredits(36);

        s4.updateGPA(2.9);
        s4.addCredits(18);

        s5.updateGPA(3.6);
        s5.addCredits(27);

        Student[] students = {s1, s2, s3, s4, s5};

        System.out.println("--- All students ---");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        Course course = new Course("OOP", "Mr. Smith", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }
        course.addStudent(s1, 9);

        System.out.println("\n--- Course info ---");
        System.out.println(course);
        System.out.println("Average GPA: " + course.courseAverageGPA());
        System.out.println("Most credits in course: " + course.highestCreditStudent());

        System.out.println("\n--- Stats ---");
        System.out.println("Top GPA student: " + getTopStudent(students));
        System.out.println("Honors count: " + countHonors(students));
        System.out.println("Total credits: " + totalCredits(students));
    }
}

