package com.fitflow.dao;

import com.fitflow.model.Coach;
import com.fitflow.exception.FitFlowException;
import java.util.List;

// DAO interface for Coach operations
public interface CoachDAO {
    // add a new coach
    void addCoach(Coach coach) throws FitFlowException;

    // update existing coach
    void updateCoach(Coach coach) throws FitFlowException;

    // delete coach by id
    void deleteCoach(String id) throws FitFlowException;

    // get coach by id
    Coach getCoach(String id) throws FitFlowException;

    // get all coaches
    List<Coach> getAllCoaches() throws FitFlowException;
}
