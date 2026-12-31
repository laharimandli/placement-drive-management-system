package com.kodnest.placement.model;

public class Candidate {

    private final int candidateId;
    private final String name;
    private final String email;
    private final String qualification;
    private final double cgpa;
    private final int backlogs;

    public Candidate(int candidateId, String name, String email,
            String qualification, double cgpa, int backlogs) {

        this.candidateId = candidateId;
        this.name = name;
        this.email = email;
        this.qualification = qualification;
        this.cgpa = cgpa;
        this.backlogs = backlogs;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getQualification() {
        return qualification;
    }

    public double getCgpa() {
        return cgpa;
    }

    public int getBacklogs() {
        return backlogs;
    }

    @Override
    public String toString() {
        return candidateId + " | " + name + " | " + email
                + " | " + qualification + " | CGPA: " + cgpa
                + " | Backlogs: " + backlogs;
    }
}
