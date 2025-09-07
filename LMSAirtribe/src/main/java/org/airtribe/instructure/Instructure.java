package org.airtribe.instructure;

public class Instructure {
    private final int instructureId;
    private String instructureName;
    private String instructureEmail;

    public Instructure(int instructureId, String instructureName, String instructureEmail) {
        this.instructureId = instructureId;
        this.instructureEmail = instructureEmail;
        this.instructureName = instructureName;
    }
    public int getInstructureId() {
        return instructureId;
    }
    public String getInstructureName() {
        return instructureName;
    }
    public void setInstructureName(String name) {
        this.instructureName = name;
    }
    public String getInstructureEmail() {
        return instructureEmail;
    }
    public void setInstructureEmail(String email) {
        this.instructureEmail = email;
    }
}
