public class Main {

    public static Student getTopStudent(Student[] arr) {
        if (arr == null || arr.length == 0) {
            return null;
        }
        Student top = null;
        for (Student s : arr) {
            if (s != null) {
                if (top == null || s.getGpa() > top.getGpa()) {
                    top = s;
                }
            }
        }
        return top;
    }

    public static int countHonors(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    public static int totalCredits(Student[] arr) {
        if (arr == null) {
            return 0;
        }
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        Student s1 = new Student("Amina Kassymova", "ST-2601", "Software Engineering");
        Student s2 = new Student("Daniyar Nurlanov", "ST-2602", "Computer Science");
        Student s3 = new Student("Alina Tulegenova", "ST-2603", "Cybersecurity");
        Student s4 = new Student("Dias Serikov", "ST-2604", "Data Science");
        Student s5 = new Student("Madina Bekova", "ST-2605", "Information Systems");

        s1.updateGPA(3.85);
        s1.addCredits(32);

        s2.updateGPA(3.40);
        s2.addCredits(28);

        s3.updateGPA(3.92);
        s3.addCredits(36);

        s4.updateGPA(3.15);
        s4.addCredits(24);

        s5.updateGPA(3.60);
        s5.addCredits(30);

        System.out.println("=== Student List ===");
        Student[] studentArray = {s1, s2, s3, s4, s5};
        for (Student s : studentArray) {
            System.out.println(s);
        }

        Course oopCourse = new Course("Object-Oriented Programming", "Dr. Kairat Akhmetov", 5);
        for (int i = 0; i < studentArray.length; i++) {
            oopCourse.addStudent(studentArray[i], i);
        }

        oopCourse.addStudent(s1, 10);

        System.out.println("\n=== Course Summary ===");
        System.out.println(oopCourse);
        System.out.printf("Course Average GPA: %.2f%n", oopCourse.courseAverageGPA());
        System.out.println("Highest Credit Student in Course: " + oopCourse.highestCreditStudent());

        System.out.println("\n=== Array Data Processing ===");
        System.out.println("Top GPA Student: " + getTopStudent(studentArray));
        System.out.println("Number of Honors Students (GPA >= 3.5): " + countHonors(studentArray));
        System.out.println("Total Credits Earned Across All Students: " + totalCredits(studentArray));
    }
}
