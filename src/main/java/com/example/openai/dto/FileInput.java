package com.example.openai.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FileInput {
    /** Numeric or string id referencing an uploaded file */
    private String id;

    /** Public URL to the file when referencing external files */
    @JsonProperty("file_url")
    private String fileUrl;

    private String filename;

    private String purpose;

    private Long bytes;

    @JsonProperty("created_at")
    private Long createdAt;

    /** Free-form metadata map */
    private Map<String, Object> metadata;
}
