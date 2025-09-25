package com.example.shortener.controller;

import com.example.shortener.dto.CreateUrlRequest;
import com.example.shortener.dto.CreateUrlResponse;
import com.example.shortener.dto.UrlDetailsResponse;
import com.example.shortener.entity.ClickEvent;
import com.example.shortener.service.UrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/urls")
@RequiredArgsConstructor
public class UrlController {
  private final UrlService urlService;

  @PostMapping
  public CreateUrlResponse create(@Valid @RequestBody CreateUrlRequest req) {
    return urlService.create(req);
  }

  @GetMapping("/{code}")
  public UrlDetailsResponse details(@PathVariable String code) {
    return urlService.details(code);
  }

  @GetMapping("/{code}/clicks")
  public Page<ClickEvent> clicks(@PathVariable String code,
                                 @RequestParam(defaultValue = "0") int page,
                                 @RequestParam(defaultValue = "20") int size) {
    return urlService.clickEvents(code, page, size);
  }
}
