package com.example.backend.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


import org.springframework.web.util.UriUtils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final RestTemplate restTemplate = new RestTemplate();

    @GetMapping("/search")
    public List<BookData> searchBooks(
            @RequestParam("query") String query,
            @RequestParam("startIndex") int startIndex,
            @RequestParam("maxResults") int maxResults,
            @RequestParam("filter") String filter
    ) throws JsonProcessingException {
        System.out.println("req recieved");
        String url = getURL(startIndex, maxResults, filter, query);
        ResponseEntity<String> response = restTemplate.getForEntity(url, String.class);
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(response.getBody());
        JsonNode itemsNode = root.path("items");
        List<BookData> booksList = new ArrayList<>();
        if (itemsNode.isArray() && itemsNode.size() > 0) {
            for (JsonNode item : itemsNode) {
                booksList.add(new BookData(item));
            }
        }
        return booksList;
    }

    public String getURL(int startIndex, int maxResults, String filter, String query) {
        switch (filter) {
            case "Title":
                return "https://www.googleapis.com/books/v1/volumes?q=" + "intitle:" +
                        UriUtils.encode(query, StandardCharsets.UTF_8) +
                        "&startIndex=" + startIndex + "&maxResults=" + maxResults;
            case "Author":
                return "https://www.googleapis.com/books/v1/volumes?q=" + "inauthor:" +
                        UriUtils.encode(query, StandardCharsets.UTF_8) +
                        "&startIndex=" + startIndex + "&maxResults=" + maxResults;
            default:
                return "https://www.googleapis.com/books/v1/volumes?q=" +
                        UriUtils.encode(query, StandardCharsets.UTF_8) +
                        "&startIndex=" + startIndex + "&maxResults=" + maxResults;
        }
    }
}
