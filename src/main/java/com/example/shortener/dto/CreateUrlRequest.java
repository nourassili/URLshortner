package com.example.shortener.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.Instant;

@Data
public class CreateUrlRequest {
  @NotBlank
  @Size(max = 2048)
  private String longUrl;

  @Size(max = 16)
  private String customCode;

  @Future(message = "expiresAt must be in the future")
  private Instant expiresAt;
}
