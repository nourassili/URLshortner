package com.example.shortener.service;

import com.example.shortener.repository.ShortUrlRepository;
import com.example.shortener.util.Base62;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
@RequiredArgsConstructor
public class CodeGenerator {
  private final ShortUrlRepository repository;
  private final SecureRandom random = new SecureRandom();

  public String generateUnique(int maxTries, int length) {
    for (int i = 0; i < maxTries; i++) {
      long n = Math.abs(random.nextLong()) >>> 1;
      String candidate = Base62.encode(n);
      if (candidate.length() > length) candidate = candidate.substring(0, length);
      if (!repository.existsByCode(candidate)) return candidate;
    }
    throw new IllegalStateException("Failed to generate unique code");
  }
}
