package com.Research.Assistant;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import com.fasterxml.jackson.databind.ObjectMapper;
@Service
public class ResearchService {
    @Value("${gemini.api.url}")
    private String geminiUrl;
    @Value("${gemini.api.key}")
    private String ApiKey;
    private final WebClient webclient;
    // this ObjectMapper class which will map the api json response to java object
    private ObjectMapper objMapper;
    public ResearchService(WebClient.Builder webclient, ObjectMapper objMapper) {
        this.webclient = webclient.build();
        this.objMapper = objMapper;
    }
    public String processContent(ResearchRequest request) {

        //builds data
        String prompt = buildPrompt(request);
        //query the Ai Model Api
        Map<String, Object> requestBody = Map.of("contents", new Object[] {
            Map.of("parts", new Object[]{
                Map.of("text", prompt)
            })
        });
        String response = webclient.post().uri(geminiUrl + ApiKey).
                                            bodyValue(requestBody).
                                                retrieve().
                                                    bodyToMono(String.class).block();

        //Return Response
        return extractTextFromResponse(response);
    }
    // the below method work is to extract the text [ main response ] from the json response

    private String extractTextFromResponse(String response) {
        try{
            GeminiResponse geminiResponse = objMapper.readValue(response, GeminiResponse.class);
            if(geminiResponse.getCandidates() != null && !geminiResponse.getCandidates().isEmpty()) {
                // Extract text from the first candidate
                GeminiResponse.Candidate firstCandidate = geminiResponse.getCandidates().get(0);
                return firstCandidate.getContent().getParts().get(0).getText();
            }
            return "No Content found in Response";
        } catch(Exception e) {

        throw new UnsupportedOperationException("Unimplemented method 'ExtractTextFromResponse'"+ e.getMessage());
        }
    }
    // the below method will build the prompt based on the operation

    public String buildPrompt(ResearchRequest request) {
        StringBuilder prompt = new StringBuilder();
        switch (request.getOperation()) {
            case "summarize":
                prompt.append("Provide a clean and clear summary of the following text in a few sentence:\n\n ");
                break;
            case "suggest":
                prompt.append("Based on the below content suggest some related topics and further reading. Format the reading with clear headings and bullet points:\n\n");
                break;

            default:
                throw new IllegalArgumentException("Unknown operation: " + request.getOperation());
        }
        prompt.append(request.getContent());
        return prompt.toString();
        }

}
