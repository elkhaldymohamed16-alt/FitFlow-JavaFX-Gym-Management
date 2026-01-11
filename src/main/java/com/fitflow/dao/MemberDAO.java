package com.fitflow.dao;

import com.fitflow.model.Member;
import com.fitflow.exception.FitFlowException;
import java.util.List;

// DAO interface for Member operations
public interface MemberDAO {
    // add a new member
    void addMember(Member member) throws FitFlowException;

    // update existing member
    void updateMember(Member member) throws FitFlowException;

    // delete member by id
    void deleteMember(String id) throws FitFlowException;

    // get member by id
    Member getMember(String id) throws FitFlowException;

    // get all members
    List<Member> getAllMembers() throws FitFlowException;
}
