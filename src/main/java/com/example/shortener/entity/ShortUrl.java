package com.example.shortener.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "short_url")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ShortUrl {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, unique = true, length = 16)
  private String code;

  @Column(name = "long_url", nullable = false, columnDefinition = "TEXT")
  private String longUrl;

  @Column(name = "created_at", nullable = false)
  private Instant createdAt;

  @Column(name = "expires_at")
  private Instant expiresAt;

  @Column(nullable = false)
  private long clicks;

  public boolean isExpired() {
    return expiresAt != null && Instant.now().isAfter(expiresAt);
  }
}
