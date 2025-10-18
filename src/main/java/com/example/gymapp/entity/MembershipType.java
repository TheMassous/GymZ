package com.example.gymapp.entity;
public enum MembershipType {
    MONTHLY(30),
    QUARTERLY(90),
    ANNUAL(365);

    private final int days;

    MembershipType(int days) {
        this.days = days;
    }

    public int getDays() {
        return days;
    }
}