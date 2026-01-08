package com.example.openai.client;

import com.example.openai.dto.ResponsesRequest;
import com.example.openai.dto.ResponsesResponse;
import io.smallrye.mutiny.Uni;
import org.eclipse.microprofile.rest.client.annotation.ClientHeaderParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@RegisterRestClient(configKey = "openai-api")
@ClientHeaderParam(name = "Authorization", value = "{getAuthHeader}")
public interface OpenAIRestClient {

    static String getAuthHeader() {
        String k = System.getenv("OPENAI_API_KEY");
        return k == null || k.isBlank() ? "" : "Bearer " + k;
    }

    @POST
    @Path("/responses")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    ResponsesResponse createResponses(ResponsesRequest request);
}
