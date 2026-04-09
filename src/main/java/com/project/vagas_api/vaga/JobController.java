package com.project.vagas_api.vaga;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
@RequiredArgsConstructor
public class JobController {
    private final JobService jobService;

    @GetMapping
    public List<Job> listJobs() {
        return jobService.listJobs();
    }

    @PostMapping
    public Job saveJob(@RequestBody JobDTO dto) {
    return jobService.save(dto);
    }

    @PostMapping("/search")
    public void fetchJobs() {
        jobService.SearchAndSaveJobs();
    }
}
