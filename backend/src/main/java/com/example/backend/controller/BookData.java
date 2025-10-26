package com.example.backend.controller;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.JsonNode;

public class BookData {
  public String title;
  public String author;
  public String date;
  public String link;
  public int pages;
  public List<String> categories;
  public String cover_url;
  public String description;

  BookData() {};

  @JsonIgnore
  BookData(JsonNode item) {
    JsonNode data = item.path("volumeInfo");
    this.title = data.path("title").asText("");
    this.author = data.path("authors").isArray() && data.path("authors").size() > 0 ? data.path("authors").get(0).asText("") : "";
    this.date = data.path("publishedDate").asText("");
    this.link = "https://books.google.com/ebooks?id=" + item.path("id").asText("");
    this.pages = data.path("pageCount").asInt(0);
    this.categories = new ArrayList<>();
    if (data.has("categories") && data.path("categories").isArray()) {
        for (JsonNode cat : data.path("categories")) {
            categories.add(cat.asText(""));
        }
    }
    this.cover_url = data.path("imageLinks").path("thumbnail").asText("");
    this.description = data.path("description").asText("");
  }

  public String getTitle() {
    return title;
  }

  public String getAuthor() {
    return author;
  }

  public String getDate() {
    return date;
  }

  public String getLink() {
    return link;
  }

  public int getPages() {
    return pages;
  }

  public List<String> getCategories() {
    return categories;
  }

  public String getCover_url() {
    return cover_url;
  }

  public String getDescription() {
    return description;
  }

}