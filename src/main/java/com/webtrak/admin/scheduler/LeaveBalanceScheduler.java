package com.webtrak.admin.scheduler;

import com.webtrak.admin.repository.LeaveBalanceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class LeaveBalanceScheduler {

    private final LeaveBalanceRepository leaveBalanceRepository;

    /**
     * Example: Add monthly leave allocation (e.g. 1 day per month for certain leave types).
     * Runs at 1 AM every 1st day of month.
     */
    @Scheduled(cron = "${webtrak.cron.leave-addition:0 0 1 1 * ?}")
    public void addMonthlyLeave() {
        log.info("Leave balance addition job ran at {}", java.time.Instant.now());
        // Custom logic: e.g. add 1 day to all active users' casual leave for current year
    }

    /**
     * Deallocation check: end allocations that have passed end date.
     * Runs daily at 2 AM.
     */
    @Scheduled(cron = "${webtrak.cron.deallocation:0 0 2 * * ?}")
    public void processDeallocations() {
        log.info("Deallocation check job ran at {}", java.time.Instant.now());
        // Could call allocation service to end allocations where endDate < today
    }
}
