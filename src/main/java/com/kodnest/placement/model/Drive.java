package com.kodnest.placement.model;

public class Drive {

    private final int driveId;
    private final String companyName;
    private final String role;
    private final double minCgpa;
    private final int maxBacklogs;

    public Drive(int driveId, String companyName, String role,
            double minCgpa, int maxBacklogs) {

        this.driveId = driveId;
        this.companyName = companyName;
        this.role = role;
        this.minCgpa = minCgpa;
        this.maxBacklogs = maxBacklogs;
    }

    public int getDriveId() {
        return driveId;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getRole() {
        return role;
    }

    public double getMinCgpa() {
        return minCgpa;
    }

    public int getMaxBacklogs() {
        return maxBacklogs;
    }

    @Override
    public String toString() {
        return driveId + " | " + companyName + " | " + role
                + " | Min CGPA: " + minCgpa
                + " | Max Backlogs: " + maxBacklogs;
    }
}
