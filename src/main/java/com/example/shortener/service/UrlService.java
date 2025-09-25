package com.example.shortener.service;

import com.example.shortener.dto.CreateUrlRequest;
import com.example.shortener.dto.CreateUrlResponse;
import com.example.shortener.dto.UrlDetailsResponse;
import com.example.shortener.entity.ClickEvent;
import com.example.shortener.entity.ShortUrl;
import com.example.shortener.exception.BadRequestException;
import com.example.shortener.exception.NotFoundException;
import com.example.shortener.repository.ClickEventRepository;
import com.example.shortener.repository.ShortUrlRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Instant;

@Service
@RequiredArgsConstructor
public class UrlService {
  private final ShortUrlRepository shortUrlRepository;
  private final ClickEventRepository clickEventRepository;
  private final CodeGenerator codeGenerator;

  @Value("${app.base-url:http://localhost:8080}")
  private String baseUrl;

  public CreateUrlResponse create(CreateUrlRequest req) {
    validateUrl(req.getLongUrl());
    String code = req.getCustomCode();
    if (code != null && !code.isBlank()) {
      if (shortUrlRepository.existsByCode(code)) {
        throw new BadRequestException("customCode already in use");
      }
    } else {
      code = codeGenerator.generateUnique(10, 8);
    }

    ShortUrl entity = ShortUrl.builder()
        .code(code)
        .longUrl(req.getLongUrl())
        .createdAt(Instant.now())
        .expiresAt(req.getExpiresAt())
        .clicks(0)
        .build();
    shortUrlRepository.save(entity);

    return CreateUrlResponse.builder()
        .code(code)
        .shortUrl(baseUrl + "/r/" + code)
        .build();
  }

  public UrlDetailsResponse details(String code) {
    ShortUrl su = shortUrlRepository.findByCode(code)
        .orElseThrow(() -> new NotFoundException("code not found"));
    return UrlDetailsResponse.builder()
        .code(su.getCode())
        .longUrl(su.getLongUrl())
        .createdAt(su.getCreatedAt())
        .expiresAt(su.getExpiresAt())
        .clicks(su.getClicks())
        .build();
  }

  @Transactional
  public String resolveAndTrack(String code, String ip, String userAgent) {
    ShortUrl su = shortUrlRepository.findByCode(code)
        .orElseThrow(() -> new NotFoundException("code not found"));
    if (su.isExpired()) throw new NotFoundException("link expired");

    su.setClicks(su.getClicks() + 1);
    clickEventRepository.save(ClickEvent.builder()
        .shortUrl(su)
        .clickedAt(Instant.now())
        .ip(ip)
        .userAgent(userAgent)
        .build());
    return su.getLongUrl();
  }

  public Page<ClickEvent> clickEvents(String code, int page, int size) {
    ShortUrl su = shortUrlRepository.findByCode(code)
        .orElseThrow(() -> new NotFoundException("code not found"));
    return clickEventRepository.findByShortUrl(su, PageRequest.of(page, size));
  }

  private void validateUrl(String s) {
    try { new URL(s); } catch (MalformedURLException e) {
      throw new BadRequestException("invalid URL");
    }
  }
}
