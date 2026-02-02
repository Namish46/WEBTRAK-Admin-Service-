package com.webtrak.admin.repository;

import com.webtrak.admin.entity.Project;
import com.webtrak.admin.entity.ProjectType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {

    Optional<Project> findByCode(String code);

    boolean existsByCode(String code);

    List<Project> findByActiveTrue();

    List<Project> findByProjectType(ProjectType projectType);
}
