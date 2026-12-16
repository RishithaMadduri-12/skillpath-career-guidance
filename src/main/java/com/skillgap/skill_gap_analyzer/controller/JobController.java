
package com.skillgap.skill_gap_analyzer.controller;

import tools.jackson.databind.JsonNode;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin
public class JobController {

    private final RestClient restClient;

    private final Map<String, CacheEntry> cache =
            new ConcurrentHashMap<>();

    private static final long CACHE_TIME_MS =
            6 * 60 * 60 * 1000L;

    public JobController() {
        this.restClient = RestClient.builder()
                .baseUrl("https://remotive.com")
                .build();
    }

    @GetMapping("/test")
    public String test() {
        return "Jobs controller is working with Remotive!";
    }

    @GetMapping
    public Map<String, Object> getJobs(
            @RequestParam(defaultValue = "developer") String query,
            @RequestParam(defaultValue = "") String location) {

        String cacheKey = query.trim().toLowerCase(Locale.ROOT);

        try {

            CacheEntry cached = cache.get(cacheKey);

            JsonNode response;

            if (cached != null &&
                    System.currentTimeMillis() - cached.time
                            < CACHE_TIME_MS) {

                response = cached.data;

            } else {

                response = restClient.get()
                        .uri(uriBuilder -> uriBuilder
                                .path("/api/remote-jobs")
                                .queryParam("search", query)
                                .build())
                        .retrieve()
                        .body(JsonNode.class);

                if (response == null) {
                    throw new RuntimeException(
                            "Empty response from Remotive");
                }

                cache.put(
                        cacheKey,
                        new CacheEntry(
                                response,
                                System.currentTimeMillis()
                        )
                );
            }

            List<Map<String, Object>> jobs =
                    new ArrayList<>();

            JsonNode jobList = response.path("jobs");

            for (JsonNode job : jobList) {

                String allowedLocation =
                        job.path("candidate_required_location")
                                .asText("");

                String normalizedLocation =
                        allowedLocation.toLowerCase(Locale.ROOT);

                String requestedLocation =
                        location.trim().toLowerCase(Locale.ROOT);

                boolean worldwide =
                        normalizedLocation.contains("worldwide")
                        || normalizedLocation.contains("anywhere")
                        || normalizedLocation.contains("all countries");

                boolean matchesLocation =
                        normalizedLocation.contains(requestedLocation)
                        || worldwide;

                // Apply location filtering only when a location is selected.
                // Worldwide and unspecified-location jobs are also retained.
                if (!location.isBlank()
                        && !allowedLocation.isBlank()
                        && !matchesLocation) {
                    continue;
                }

                Map<String, Object> company =
                        new LinkedHashMap<>();

                company.put(
                        "display_name",
                        job.path("company_name")
                                .asText("Company not specified")
                );

                Map<String, Object> jobLocation =
                        new LinkedHashMap<>();

                jobLocation.put(
                        "display_name",
                        allowedLocation.isBlank()
                                ? "Remote"
                                : allowedLocation
                );

                Map<String, Object> item =
                        new LinkedHashMap<>();

                item.put("id", job.path("id").asLong());

                item.put(
                        "title",
                        job.path("title").asText("Job title")
                );

                item.put("company", company);
                item.put("location", jobLocation);

                item.put(
                        "redirect_url",
                        job.path("url").asText("")
                );

                item.put(
                        "description",
                        job.path("description").asText("")
                );

                item.put(
                        "salary",
                        job.path("salary").asText("Not specified")
                );

                item.put(
                        "created",
                        job.path("publication_date").asText("")
                );

                item.put(
                        "contract_type",
                        job.path("job_type").asText("")
                );

                item.put(
                        "category",
                        job.path("category").asText("")
                );

                item.put("tags", job.path("tags"));
                item.put("source", "Remotive");

                item.put(
                        "source_url",
                        job.path("url").asText("")
                );

                jobs.add(item);
            }

            Map<String, Object> result =
                    new LinkedHashMap<>();

            result.put("count", jobs.size());
            result.put("results", jobs);
            result.put("source", "Remotive");
            result.put("source_url", "https://remotive.com/");

            return result;

        } catch (Exception e) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_GATEWAY,
                    "Unable to retrieve jobs from Remotive: "
                            + e.getMessage()
            );
        }
    }

    private static class CacheEntry {

        private final JsonNode data;
        private final long time;

        private CacheEntry(JsonNode data, long time) {
            this.data = data;
            this.time = time;
        }
    }
}
