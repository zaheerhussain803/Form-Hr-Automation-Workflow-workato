package com.workato.com.Controllers;

import com.workato.com.Payloads.JobApplicationRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;

@Controller
public class JobApplicationController {

    private final RestClient restClient;

    @Value("${workato.api.url}")
    private String workatoApiUrl;

    @Value("${workato.api.token}")
    private String workatoApiToken;

    public JobApplicationController(RestClient.Builder builder) {
        this.restClient = builder.build();
    }

    @PostMapping("/apply")
    public String applyJob(
            @RequestParam String Name,
            @RequestParam String Email,
            @RequestParam String Role,
            @RequestParam("Job_Field") String JobField,
            Model model) {

        JobApplicationRequest request = new JobApplicationRequest(Name, Email, Role, JobField);

        System.out.println("➡ Workato URL: " + workatoApiUrl);
        System.out.println("➡ Workato Token: [" + workatoApiToken + "]"); // check no quotes/spaces

        ResponseEntity<String> response = restClient.post()
                .uri(workatoApiUrl)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .header("api-token", workatoApiToken)   // ✅ must be exact
                .body(request)
                .retrieve()
                .toEntity(String.class);

        model.addAttribute("message", "Application submitted! Workato response: " + response.getBody());
        return "success";
    }
}
