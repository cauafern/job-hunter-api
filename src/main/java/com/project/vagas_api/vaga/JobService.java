package com.project.vagas_api.vaga;

import com.project.vagas_api.scraper.ProgramathorScraper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobRepository jobRepository;
    private final ProgramathorScraper programathorScraper;

    public Job save(JobDTO dto){
        if (jobRepository.existsByJobLink(dto.getJobLink())){
            return null;
        } else {
            Job job = Job.builder().
                    title(dto.getTitle()).business(dto.getBusiness()).location(dto.getLocation()).modality(dto.getModality()).technologies(dto.getTechnologies()).jobLink(dto.getJobLink()).dateFound(dto.getDateFound()).build();
            return jobRepository.save(job);
        }
    }

    public List<Job> listJobs(){
        return jobRepository.findAll();
    }

    public void SearchAndSaveJobs(){
        List<JobDTO> jobs = programathorScraper.fetchJobs();
        for (JobDTO dto: jobs){
            save(dto);
        }
    }
}
