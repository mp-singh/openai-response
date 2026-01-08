package com.example.openai.service;

import com.example.openai.client.OpenAIRestClient;
import com.example.openai.dto.Message;
import com.example.openai.dto.ResponsesRequest;
import com.example.openai.dto.ResponsesResponse;
import com.example.openai.dto.Tool;
import com.example.openai.dto.Reasoning;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.JsonNode;
import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import java.util.Objects;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ApplicationScoped
public class OpenAIService {

    @Inject
    @RestClient
    OpenAIRestClient openAIRestClient;

    private static final ObjectMapper MAPPER = new ObjectMapper();

    /**
     * Forward a prepared {@link ResponsesRequest} to the OpenAI REST client.
     */
    public ResponsesResponse createResponses(ResponsesRequest request) {
        Objects.requireNonNull(request, "request must not be null");
        return openAIRestClient.createResponses(request);
    }

    /**
     * Build a minimal {@link ResponsesRequest} using model and input text.
     */
    public ResponsesRequest buildSimpleRequest(String model, String input) {
        JsonNode in = MAPPER.valueToTree(input);
        return ResponsesRequest.builder()
            .model(model)
            .input(in)
            .build();
    }

    /**
     * Convenience: build a simple request and send it.
     */
    public ResponsesResponse createFromPrompt(String model, String prompt) {
        ResponsesRequest req = buildSimpleRequest(model, prompt);
        return createResponses(req);
    }

    // ---------- Example request builders and senders ----------

    public ResponsesRequest exampleTextInputRequest(String model, String text) {
        JsonNode in = MAPPER.valueToTree(text);
        return ResponsesRequest.builder()
            .model(model)
            .input(in)
            .maxOutputTokens(512)
            .temperature(0.7)
            .build();
    }

    public ResponsesResponse createTextInput(String model, String text) {
        return createResponses(exampleTextInputRequest(model, text));
    }

    public ResponsesRequest exampleFileInputRequest(String model, String fileId, String instruction) {
        // Build a typed FileInput reference and attach to the request
        com.example.openai.dto.FileInput file = com.example.openai.dto.FileInput.builder()
            .id(fileId)
            .build();

        JsonNode in = MAPPER.valueToTree(instruction);
        return ResponsesRequest.builder()
            .model(model)
            .input(in)
            .files(Collections.singletonList(file))
            .build();
    }

    public ResponsesResponse createFileInput(String model, String fileId, String instruction) {
        return createResponses(exampleFileInputRequest(model, fileId, instruction));
    }

    public ResponsesRequest exampleFileSearchRequest(String model, String query, List<String> fileIds) {
        // Build a typed file_search tool descriptor and attach to the request's tools list
        Tool fileSearch = Tool.builder()
            .type("file_search")
            .description("Search over vector store files")
            .vectorStoreIds(fileIds)
            .maxNumResults(20)
            .build();

        JsonNode in = MAPPER.valueToTree(query);
        return ResponsesRequest.builder()
            .model(model)
            .input(in)
            .tools(Collections.singletonList(fileSearch))
            .build();
    }

    public ResponsesResponse createFileSearch(String model, String query, List<String> fileIds) {
        return createResponses(exampleFileSearchRequest(model, query, fileIds));
    }

    public ResponsesRequest exampleStreamingRequest(String model, String prompt) {
        JsonNode in = MAPPER.valueToTree(prompt);
        return ResponsesRequest.builder()
            .model(model)
            .input(in)
            .stream(Boolean.TRUE)
            .build();
    }

    public ResponsesResponse createStreaming(String model, String prompt) {
        // Note: the REST client here is synchronous; this still sets `stream=true` on the request
        return createResponses(exampleStreamingRequest(model, prompt));
    }

    public ResponsesRequest exampleFunctionsRequest(String model, String prompt, List<Tool> functions) {
        // Functions are passed as typed Tool objects (type="function")
        Message user = Message.builder().role("user").content(prompt).build();
        JsonNode in = MAPPER.valueToTree(Arrays.asList(user));

        return ResponsesRequest.builder()
            .model(model)
            .input(in)
            .tools(functions)
            .build();
    }

    public ResponsesResponse createWithFunctions(String model, String prompt, List<Tool> functions) {
        return createResponses(exampleFunctionsRequest(model, prompt, functions));
    }

    public ResponsesRequest exampleReasoningRequest(String model, String prompt) {
        Reasoning reasoning = Reasoning.builder().effort("medium").build();

        JsonNode in = MAPPER.valueToTree(prompt);

        return ResponsesRequest.builder()
            .model(model)
            .input(in)
            .reasoning(reasoning)
            .build();
    }

    public ResponsesResponse createWithReasoning(String model, String prompt) {
        return createResponses(exampleReasoningRequest(model, prompt));
    }
}
