package com.example.openai.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Reasoning {
    /** e.g. "low", "medium", "high" */
    private String effort;
}
