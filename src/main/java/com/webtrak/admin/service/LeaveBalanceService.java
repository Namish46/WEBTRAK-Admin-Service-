package com.webtrak.admin.service;

import com.webtrak.admin.dto.LeaveBalanceDto;
import com.webtrak.admin.entity.LeaveBalance;
import com.webtrak.admin.exception.BadRequestException;
import com.webtrak.admin.repository.LeaveBalanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Year;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LeaveBalanceService {

    private final LeaveBalanceRepository leaveBalanceRepository;

    @Transactional
    public LeaveBalanceDto createOrUpdate(LeaveBalanceDto dto) {
        LeaveBalance lb = leaveBalanceRepository
                .findByUserIdAndYearAndLeaveType(dto.getUserId(), dto.getYear(), dto.getLeaveType())
                .orElse(LeaveBalance.builder()
                        .userId(dto.getUserId())
                        .year(dto.getYear())
                        .leaveType(dto.getLeaveType())
                        .totalAllowed(dto.getTotalAllowed())
                        .used(dto.getUsed() != null ? dto.getUsed() : 0.0)
                        .balance(dto.getTotalAllowed() - (dto.getUsed() != null ? dto.getUsed() : 0.0))
                        .build());
        if (lb.getId() == null) {
            lb.setBalance(lb.getTotalAllowed() - lb.getUsed());
        } else {
            if (dto.getTotalAllowed() != null) lb.setTotalAllowed(dto.getTotalAllowed());
            if (dto.getUsed() != null) lb.setUsed(dto.getUsed());
            lb.setBalance(lb.getTotalAllowed() - lb.getUsed());
        }
        lb = leaveBalanceRepository.save(lb);
        return toDto(lb);
    }

    @Transactional(readOnly = true)
    public List<LeaveBalanceDto> findByUserId(Long userId) {
        return leaveBalanceRepository.findByUserId(userId).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<LeaveBalanceDto> findByUserIdAndYear(Long userId, Year year) {
        return leaveBalanceRepository.findByUserIdAndYear(userId, year).stream().map(this::toDto).collect(Collectors.toList());
    }

    private LeaveBalanceDto toDto(LeaveBalance lb) {
        return LeaveBalanceDto.builder()
                .id(lb.getId())
                .userId(lb.getUserId())
                .year(lb.getYear())
                .leaveType(lb.getLeaveType())
                .totalAllowed(lb.getTotalAllowed())
                .used(lb.getUsed())
                .balance(lb.getBalance())
                .build();
    }
}
