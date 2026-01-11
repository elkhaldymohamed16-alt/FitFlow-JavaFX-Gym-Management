package com.fitflow.util;

import com.fitflow.controller.MainController;
import com.fitflow.model.Member;
import com.fitflow.service.MemberService;
import com.fitflow.exception.FitFlowException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

// background thread to watch for membership expirations
public class MembershipExpirationWatcher implements Runnable {
    private final MemberService memberService;
    private MainController controller;
    private volatile boolean running = true;
    private boolean scanPending = false;

    public MembershipExpirationWatcher(MemberService memberService) {
        this.memberService = memberService;
    }

    public void setController(MainController controller) {
        this.controller = controller;
        triggerScan();
    }

    public void stop() {
        this.running = false;
        triggerScan();
    }

    @Override
    public void run() {
        while (running) {
            try {
                if (controller != null) {
                    performScan();
                } else {
                    System.out.println("[Automation] Waiting for controller to be initialized...");
                }

                synchronized (this) {
                    if (!scanPending && running) {
                        // wait for 24 hours or until triggered
                        this.wait(86400000);
                    }
                    scanPending = false;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    // trigger a scan manually
    public synchronized void triggerScan() {
        scanPending = true;
        this.notify();
    }

    // scan for memberships expiring soon
    private void performScan() {
        try {
            System.out.println("[Automation] Scanning for memberships expiring in < 3 days...");
            List<Member> members = memberService.getAllMembers();
            LocalDate today = LocalDate.now();
            int alertsCount = 0;

            for (Member member : members) {
                if (member.getEndDate() == null) continue;
                long daysUntilExpiration = ChronoUnit.DAYS.between(today, member.getEndDate());

                // check each member's expiration date
                System.out.println("[Automation] Checking: " + member.getName() + " (Ends: " + member.getEndDate() + ", Days left: " + daysUntilExpiration + ")");

                // notify if expiring in 1, 2, or 3 days
                if (daysUntilExpiration == 1 || daysUntilExpiration == 2 || daysUntilExpiration == 3) {
                    String msg = "Member " + member.getName() + " expires in " + daysUntilExpiration + " day(s)!";
                    System.err.println("!!! ALERT: " + msg);
                    if (controller != null) {
                        controller.addNotification(msg);
                    }
                    alertsCount++;
                }
            }
            
            if (alertsCount > 0) {
                System.out.println("[Automation] Total alerts triggered: " + alertsCount);
            } else {
                System.out.println("[Automation] No urgent expirations found.");
            }
        } catch (FitFlowException e) {
            System.err.println("Automation Error: " + e.getMessage());
        }
    }
}
