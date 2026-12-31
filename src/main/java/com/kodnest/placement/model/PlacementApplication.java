package com.kodnest.placement.model;

import java.time.LocalDate;

public class PlacementApplication {

    private final int applicationId;
    private final int candidateId;
    private final int driveId;
    private final String status;
    private final LocalDate appliedDate;

    public PlacementApplication(int applicationId, int candidateId,
            int driveId, String status, LocalDate appliedDate) {

        this.applicationId = applicationId;
        this.candidateId = candidateId;
        this.driveId = driveId;
        this.status = status;
        this.appliedDate = appliedDate;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public int getCandidateId() {
        return candidateId;
    }

    public int getDriveId() {
        return driveId;
    }

    public String getStatus() {
        return status;
    }

    public LocalDate getAppliedDate() {
        return appliedDate;
    }

    @Override
    public String toString() {
        return applicationId + " | Candidate: " + candidateId
                + " | Drive: " + driveId
                + " | " + status + " | " + appliedDate;
    }
}
