package com.fitflow.dao;

import com.fitflow.config.AppConfig;
import com.fitflow.model.Member;
import com.fitflow.model.MembershipType;
import com.fitflow.exception.FitFlowException;
import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CSVMemberDAO implements MemberDAO {
    private static final String FILE_PATH = AppConfig.CSV_FILE_PATH;
    private static final String DELIMITER = ",";

    public CSVMemberDAO() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public void addMember(Member member) throws FitFlowException {
        List<Member> members = getAllMembers();
        members.add(member);
        saveAll(members);
    }

    @Override
    public void updateMember(Member member) throws FitFlowException {
        List<Member> members = getAllMembers();
        boolean found = false;
        for (int i = 0; i < members.size(); i++) {
            if (members.get(i).getId().equals(member.getId())) {
                members.set(i, member);
                found = true;
                break;
            }
        }
        if (found) {
            saveAll(members);
        } else {
            throw new FitFlowException("Member not found: " + member.getId());
        }
    }

    @Override
    public void deleteMember(String id) throws FitFlowException {
        List<Member> members = getAllMembers();
        if (members.removeIf(m -> m.getId().equals(id))) {
            saveAll(members);
        } else {
            throw new FitFlowException("Member not found: " + id);
        }
    }

    @Override
    public Member getMember(String id) throws FitFlowException {
        return getAllMembers().stream()
                .filter(m -> m.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new FitFlowException("Member not found: " + id));
    }

    @Override
    public List<Member> getAllMembers() throws FitFlowException {
        List<Member> members = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] values = line.split(DELIMITER);
                if (values.length == 6) {
                    Member member = new Member(
                            values[0],
                            values[1],
                            values[2],
                            MembershipType.valueOf(values[3]),
                            LocalDate.parse(values[4]),
                            LocalDate.parse(values[5])
                    );
                    members.add(member);
                }
            }
        } catch (IOException e) {
            throw new FitFlowException("Error reading CSV file", e);
        } catch (Exception e) {
            throw new FitFlowException("Error parsing CSV data", e);
        }
        return members;
    }

    private void saveAll(List<Member> members) throws FitFlowException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Member m : members) {
                pw.println(String.join(DELIMITER,
                        m.getId(),
                        m.getName(),
                        m.getPhone(),
                        m.getMembershipType().name(),
                        m.getStartDate().toString(),
                        m.getEndDate().toString()
                ));
            }
        } catch (IOException e) {
            throw new FitFlowException("Error writing to CSV file", e);
        }
    }
}
