package com.example.shortener.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "click_event")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ClickEvent {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "short_url_id", nullable = false)
  private ShortUrl shortUrl;

  @Column(name = "clicked_at", nullable = false)
  private Instant clickedAt;

  private String ip;
  @Column(name = "user_agent", columnDefinition = "TEXT")
  private String userAgent;
}
