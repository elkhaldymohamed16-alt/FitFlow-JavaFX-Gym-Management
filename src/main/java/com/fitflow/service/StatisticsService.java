package com.fitflow.service;

import com.fitflow.dao.MemberDAO;
import com.fitflow.dao.CoachDAO;
import com.fitflow.model.Member;
import com.fitflow.model.MembershipType;
import com.fitflow.exception.FitFlowException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// service for calculating statistics
public class StatisticsService {
    private final MemberDAO memberDAO;
    private final CoachDAO coachDAO;

    public StatisticsService(MemberDAO memberDAO, CoachDAO coachDAO) {
        this.memberDAO = memberDAO;
        this.coachDAO = coachDAO;
    }

    // calculate total revenue from members
    public double calculateTotalRevenue() throws FitFlowException {
        return memberDAO.getAllMembers().stream()
                .mapToDouble(m -> m.getMembershipType() == MembershipType.MONTHLY ? 50.0 : 500.0)
                .sum();
    }

    // group members by type
    public Map<MembershipType, Long> getMembersCountByType() throws FitFlowException {
        return memberDAO.getAllMembers().stream()
                .collect(Collectors.groupingBy(Member::getMembershipType, Collectors.counting()));
    }

    // count active members
    public long getActiveMembersCount() throws FitFlowException {
        return memberDAO.getAllMembers().stream()
                .filter(m -> !m.getEndDate().isBefore(java.time.LocalDate.now()))
                .count();
    }

    // get total members count
    public long getTotalMembersCount() throws FitFlowException {
        return memberDAO.getAllMembers().size();
    }

    // get coaches count
    public long getCoachesCount() throws FitFlowException {
        return coachDAO.getAllCoaches().size();
    }

    // mock data for most active coaches
    public List<String> getMostActiveCoaches() {
        return List.of("Coach John", "Coach Sarah", "Coach Mike");
    }
}
