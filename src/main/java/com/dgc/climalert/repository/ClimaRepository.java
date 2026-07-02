package com.dgc.climalert.repository;

import com.dgc.climalert.models.Clima;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClimaRepository extends JpaRepository<Clima, Long> {
    java.util.List<Clima> findAllByOrderByFechaRegistroAsc();
    Clima findTopByOrderByFechaRegistroDesc();
}