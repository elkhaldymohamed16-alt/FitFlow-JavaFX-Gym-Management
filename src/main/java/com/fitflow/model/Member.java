package com.fitflow.model;

import java.time.LocalDate;

// Member class represents a gym member with their subscription details
public class Member {
    private String id;
    private String name;
    private String phone;
    private MembershipType membershipType;
    private LocalDate startDate;
    private LocalDate endDate;

    // empty constructor
    public Member() {}

    // constructor with all fields
    public Member(String id, String name, String phone, MembershipType membershipType, LocalDate startDate, LocalDate endDate) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.membershipType = membershipType;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(MembershipType membershipType) {
        this.membershipType = membershipType;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    @Override
    public String toString() {
        return "Member{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", membershipType=" + membershipType +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                '}';
    }
}
