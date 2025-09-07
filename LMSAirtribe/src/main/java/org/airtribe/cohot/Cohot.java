package org.airtribe.cohot;

import org.airtribe.instructure.Instructure;
import org.airtribe.learner.Learner;

import java.util.ArrayList;
import java.util.List;

public class Cohot {
    private int cohortId;
    private String cohortName;
    private String cohortDescription;
    private List<Learner> learners;
    private List<Instructure> instructures;

    public Cohot(int cohortId, String cohortName, String cohortDescription) {
        this.cohortId = cohortId;
        this.cohortName = cohortName;
        this.cohortDescription = cohortDescription;
        this.learners = new ArrayList<>();
        this.instructures = new ArrayList<>();
    }
    public Cohot(int cohortId, String cohortName, String cohortDescription, List<Learner> learners, List<Instructure> instructor) {
        this(cohortId, cohortName, cohortDescription);
        this.learners = learners;
        this.instructures = instructor;
    }

    public int getCohortId() {
        return cohortId;
    }
    public void setCohortId(int cohortId) {
        this.cohortId = cohortId;
    }
    public String getCohortName() {
        return cohortName;
    }
    public void setCohortName(String name) {
        this.cohortName = name;
    }
    public String getCohortDescription() {
        return cohortDescription;
    }
    public void setCohortDescription(String cohortDescription) {
        this.cohortDescription = cohortDescription;
    }
    public void addLearners(Learner learner) {
        this.learners.add(learner);
    }
    public List<Learner> getLearners() {
        return this.learners;
    }
    public void addInstructor(Instructure instructor) {
        this.instructures.add(instructor);
    }
    public List<Instructure> getInstructors() {
        return this.instructures;
    }
}
