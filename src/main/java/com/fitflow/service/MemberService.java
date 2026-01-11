package com.fitflow.service;

import com.fitflow.dao.MemberDAO;
import com.fitflow.model.Member;
import com.fitflow.model.MembershipType;
import com.fitflow.exception.FitFlowException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// service layer for member business logic
public class MemberService {
    private final MemberDAO memberDAO;

    public MemberService(MemberDAO memberDAO) {
        this.memberDAO = memberDAO;
    }

    // add new member
    public void addMember(Member member) throws FitFlowException {
        validateDates(member);
        memberDAO.addMember(member);
    }

    // update member info
    public void updateMember(Member member) throws FitFlowException {
        validateDates(member);
        memberDAO.updateMember(member);
    }

    // validate that end date is after start date
    private void validateDates(Member member) throws FitFlowException {
        if (member.getEndDate().isBefore(member.getStartDate())) {
            throw new FitFlowException("End date cannot be before start date.");
        }
    }

    // delete member
    public void deleteMember(String id) throws FitFlowException {
        memberDAO.deleteMember(id);
    }

    // get all members
    public List<Member> getAllMembers() throws FitFlowException {
        return memberDAO.getAllMembers();
    }

    // count active members using streams
    public long getActiveMembersCount() throws FitFlowException {
        return memberDAO.getAllMembers().stream()
                .filter(m -> !m.getEndDate().isBefore(java.time.LocalDate.now()))
                .count();
    }

    // group members by membership type
    public Map<MembershipType, Long> getMembersCountByType() throws FitFlowException {
        return memberDAO.getAllMembers().stream()
                .collect(Collectors.groupingBy(Member::getMembershipType, Collectors.counting()));
    }

    // find most popular membership type
    public MembershipType getMostPopularMembershipType() throws FitFlowException {
        return getMembersCountByType().entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    // calculate total revenue from all members
    public double calculateTotalRevenue() throws FitFlowException {
        return memberDAO.getAllMembers().stream()
                .mapToDouble(m -> m.getMembershipType() == MembershipType.MONTHLY ? 50.0 : 500.0)
                .sum();
    }
}
