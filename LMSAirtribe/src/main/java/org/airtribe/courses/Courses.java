package org.airtribe.courses;

import org.airtribe.cohot.Cohot;
import java.util.*;

public abstract class Courses {
    private final int courseId;
    private String name;
    private String description;
    private Medium courseMedium;
    private final List<Cohot> cohorts = new ArrayList<>();

    Courses(int courseId, String name, String description, Medium courseMedium) {
        this.courseId = courseId;
        this.name = name;
        this.description = description;
        this.courseMedium = courseMedium;
    }

    public int getCourseId() {
        return courseId;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public Medium getCourseMedium() {
        return courseMedium;
    }
    public void setDescription(Medium courseMedium) {
        this.courseMedium = courseMedium;
    }
    public void addCohort(Cohot cohort) {
        this.cohorts.add(cohort);
    }
    public List<Cohot> getCohorts() {
        return cohorts;
    }
}
