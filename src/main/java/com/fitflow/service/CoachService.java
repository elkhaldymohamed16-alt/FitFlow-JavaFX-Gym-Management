package com.fitflow.service;

import com.fitflow.dao.CoachDAO;
import com.fitflow.model.Coach;
import com.fitflow.exception.FitFlowException;
import java.util.List;

// service layer for coach business logic
public class CoachService {
    private final CoachDAO coachDAO;

    public CoachService(CoachDAO coachDAO) {
        this.coachDAO = coachDAO;
    }

    // add new coach
    public void addCoach(Coach coach) throws FitFlowException {
        coachDAO.addCoach(coach);
    }

    // update coach info
    public void updateCoach(Coach coach) throws FitFlowException {
        coachDAO.updateCoach(coach);
    }

    // delete coach
    public void deleteCoach(String id) throws FitFlowException {
        coachDAO.deleteCoach(id);
    }

    // get all coaches
    public List<Coach> getAllCoaches() throws FitFlowException {
        return coachDAO.getAllCoaches();
    }
}
