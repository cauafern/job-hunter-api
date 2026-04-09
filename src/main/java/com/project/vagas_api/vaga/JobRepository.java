package com.project.vagas_api.vaga;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    boolean existsByJobLink(String jobLink);
}
