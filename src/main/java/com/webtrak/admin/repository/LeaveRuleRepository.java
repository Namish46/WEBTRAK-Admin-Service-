package com.webtrak.admin.repository;

import com.webtrak.admin.entity.LeaveRule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveRuleRepository extends JpaRepository<LeaveRule, Long> {

    Optional<LeaveRule> findByLeaveTypeAndUserType(String leaveType, String userType);

    List<LeaveRule> findByLeaveType(String leaveType);

    List<LeaveRule> findByUserType(String userType);
}
