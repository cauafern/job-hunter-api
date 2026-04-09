package com.project.vagas_api.vaga;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String business;
    private String location;
    private String modality;
    private String technologies;

    @Column(name = "job_link", unique = true)
    private String jobLink;
    private LocalDate dateFound;
}
