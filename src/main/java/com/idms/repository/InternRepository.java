package com.idms.repository;

import com.idms.entity.Intern;
import com.idms.enumClasses.IDCardType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternRepository extends JpaRepository<Intern, Long> {
    boolean existsByInternId(String internId);
    List<Intern> findByNameContainingIgnoreCase(String name);
    List<Intern> findByIdCardType(IDCardType type);
}
