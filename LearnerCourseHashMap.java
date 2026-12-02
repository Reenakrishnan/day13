
import java.util.*;

class Learner {
    int id;
    String name;

    Learner(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Learner))
            return false;

        Learner l = (Learner) obj;
        return this.id == l.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}

class Course {
    int courseId;
    String courseName;

    Course(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Course))
            return false;

        Course c = (Course) obj;
        return this.courseId == c.courseId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }
}

public class LearnerCourseHashMap {
    public static void main(String[] args) {

        Learner l1 = new Learner(101, "Asha");
        Learner l2 = new Learner(101, "Asha");

        Course c1 = new Course(1, "Java");
        Course c2 = new Course(1, "Java");

        HashMap<Learner, HashMap<Course, Integer>> map =
            new HashMap<>();

        HashMap<Course, Integer> courses = new HashMap<>();

        courses.put(c1, 90);
        map.put(l1, courses);

        System.out.println("Learner objects equal: " +
                           l1.equals(l2));

        System.out.println("Course objects equal: " +
                           c1.equals(c2));

        System.out.println("Attendance: " +
                           map.get(l2).get(c2) + "%");
    }
}
