package Task3;

import java.util.ArrayList;


public class Main {
    static void main(String[] args) {
        ArrayList<Course> list = new ArrayList<>();
        Course course = new VideoCourse();
        Course course1 = new LiveClass();
        Course course2 = new InteractiveTest();
        list.add(course);
        list.add(course1);
        list.add(course2);
        course.start();
        course1.start();
        course2.start();
    }
}
