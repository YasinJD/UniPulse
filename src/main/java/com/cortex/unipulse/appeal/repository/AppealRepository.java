package com.cortex.unipulse.appeal.repository;

import com.cortex.unipulse.appeal.entity.Appeal;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AppealRepository extends JpaRepository<Appeal, UUID> {
}
