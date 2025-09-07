package org.airtribe.learner;

import org.airtribe.courses.Medium;

public class Learner {
    private final int learnerId;
    private String learnerName;
    private String phoneNumber;
    private Medium learnerLanguage;

    public Learner(int learnerId, String learnerName, String phoneNumber, Medium learnerLanguage) {
        this.learnerId = learnerId;
        this.learnerName = learnerName;
        this.phoneNumber = phoneNumber;
        this.learnerLanguage = learnerLanguage;
    }

    public int getLearnerId() {
        return learnerId;
    }
    public String getLearnerName() {
        return learnerName;
    }
    public void setLearnerName(String name) {
        this.learnerName = name;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String number) {
        this.phoneNumber = number;
    }
    public Medium getLearnerLanguage() {
        return learnerLanguage;
    }
    public void setLearnerLanguage(Medium language) {
        this.learnerLanguage = language;
    }
}
