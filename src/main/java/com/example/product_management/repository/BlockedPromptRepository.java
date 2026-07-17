package com.example.product_management.repository;

import com.example.product_management.model.BlockedPrompt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlockedPromptRepository extends JpaRepository<BlockedPrompt, Long> {
}
