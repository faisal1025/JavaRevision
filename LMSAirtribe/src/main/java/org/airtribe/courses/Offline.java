package org.airtribe.courses;

public class Offline extends Courses {
    private String location;

    public Offline(int courseId, String name, String description, Medium courseMedium, String location) {
        super(courseId, name, description, courseMedium);
        this.location = location;
    }

    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }

}
