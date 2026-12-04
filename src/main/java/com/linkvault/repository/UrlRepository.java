package com.linkvault.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.linkvault.entity.UrlEntity;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<UrlEntity, Long> {

    Optional<UrlEntity> findByShortCode(String shortCode);

    boolean existsByShortCode(String shortCode);
}