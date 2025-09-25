package com.example.shortener.dto;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class CreateUrlResponse {
  String code;
  String shortUrl;
}
