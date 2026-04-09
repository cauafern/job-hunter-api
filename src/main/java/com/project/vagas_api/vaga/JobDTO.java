package com.project.vagas_api.vaga;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobDTO {
    private String title;
    private String business;
    private String location;
    private String modality;
    private String technologies;
    private String jobLink;
    private LocalDate dateFound;
}
