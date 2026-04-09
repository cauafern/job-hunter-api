package com.project.vagas_api.vaga;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JobServiceTest {
    @Mock
    private JobRepository jobRepository;

    @InjectMocks
    private JobService jobService;

    @Test
    @DisplayName("You shouldn't save a job posting if the link already exists in the database")
    void DoNotSaveDuplicateJob() {
        String linkRepeated = "https://programathor.com.br/jobs/999";
        JobDTO dto = JobDTO.builder()
                .title("Test Job")
                .jobLink(linkRepeated)
                .build();

        when(jobRepository.existsByJobLink(linkRepeated)).thenReturn(true);

        jobService.save(dto);

        verify(jobRepository, Mockito.times(0)).save(any());
}

    @Test
    @DisplayName("You should successfully save the job posting when the link is new")
    void mustSaveNewJob() {
        String newLink = "https://programathor.com.br/jobs/novo-link";
        JobDTO dto = JobDTO.builder()
                .title("Job Java")
                .jobLink(newLink)
                .dateFound(LocalDate.now())
                .build();

        // When asked if it exists, answer FALSE
        when(jobRepository.existsByJobLink(newLink)).thenReturn(false);

        jobService.save(dto);

        // We verified that the save method was called exactly once
        verify(jobRepository, Mockito.times(1)).save(any(Job.class));
    }
}

