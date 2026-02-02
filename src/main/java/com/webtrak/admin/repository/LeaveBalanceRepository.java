package com.webtrak.admin.repository;

import com.webtrak.admin.entity.LeaveBalance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Year;
import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance, Long> {

    List<LeaveBalance> findByUserId(Long userId);

    List<LeaveBalance> findByUserIdAndYear(Long userId, Year year);

    Optional<LeaveBalance> findByUserIdAndYearAndLeaveType(Long userId, Year year, String leaveType);
}
