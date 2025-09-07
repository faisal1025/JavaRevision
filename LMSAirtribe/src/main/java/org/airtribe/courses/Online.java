package org.airtribe.courses;

public class Online extends Courses{
    private String url;

    public Online(int courseId, String name, String description, Medium courseMedium, String url) {
        super(courseId, name, description, courseMedium);
        this.url = url;
    }

    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }
}
