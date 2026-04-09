package com.project.vagas_api.scraper;

import com.project.vagas_api.vaga.JobDTO;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Component
public class ProgramathorScraper {
    public List<JobDTO> fetchJobs() {
        List<JobDTO> jobs = new ArrayList<>();
        int totalPages = 10;


        try {
            for (int page = 1; page <= totalPages; page++) {
                Document doc = Jsoup.connect("https://programathor.com.br/jobs?page=" + page)
                        .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 Chrome/120.0.0.0 Safari/537.36")
                        .timeout(10000)
                        .get();

                Elements cards = doc.select(".cell-list");


                for (Element card : cards) {
                    String title = card.select("h3.text-24").text();
                    String link = "https://programathor.com.br" + card.select("a").attr("href");
                    Elements spans = card.select(".cell-list-content-icon span");
                    String business = !spans.isEmpty() ? spans.getFirst().text() : "";
                    String location = spans.size() > 1 ? spans.get(1).text() : "";
                    String technologies = card.select(".tag-list").eachText().toString();
                    String modality = !spans.isEmpty() ? Objects.requireNonNull(spans.last()).text() : "";

                    if (title.isEmpty()) continue;

                    JobDTO dto = JobDTO.builder()
                            .title(title)
                            .jobLink(link)
                            .business(business)
                            .location(location)
                            .technologies(technologies)
                            .modality(modality)
                            .dateFound(LocalDate.now())
                            .build();

                    jobs.add(dto);
                }
                Thread.sleep(1000);
            }
            return jobs;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }
}
