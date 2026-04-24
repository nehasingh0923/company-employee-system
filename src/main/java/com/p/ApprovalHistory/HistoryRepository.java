package com.p.ApprovalHistory;

import org.springframework.data.jpa.repository.JpaRepository;

import com.p.entity.ApprovalHistory;

public interface HistoryRepository extends JpaRepository<ApprovalHistory, Long> {

}
