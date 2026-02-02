package com.webtrak.admin.repository;

import com.webtrak.admin.entity.Allocation;
import com.webtrak.admin.entity.AllocationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AllocationRepository extends JpaRepository<Allocation, Long> {

    List<Allocation> findByUserId(Long userId);

    List<Allocation> findByProject_Id(Long projectId);

    List<Allocation> findByUserIdAndAllocationType(Long userId, AllocationType type);

    @Query("SELECT a FROM Allocation a WHERE a.userId = :userId AND a.startDate <= :date AND (a.endDate IS NULL OR a.endDate >= :date)")
    List<Allocation> findActiveByUserIdAndDate(@Param("userId") Long userId, @Param("date") LocalDate date);
}
