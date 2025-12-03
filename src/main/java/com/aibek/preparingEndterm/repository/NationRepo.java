package com.aibek.preparingEndterm.repository;

import com.aibek.preparingEndterm.entity.NationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NationRepo extends JpaRepository<NationEntity,Long> {
}
