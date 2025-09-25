package com.example.shortener.dto;

import lombok.Builder;
import lombok.Value;

import java.time.Instant;

@Value
@Builder
public class UrlDetailsResponse {
  String code;
  String longUrl;
  Instant createdAt;
  Instant expiresAt;
  long clicks;
}
