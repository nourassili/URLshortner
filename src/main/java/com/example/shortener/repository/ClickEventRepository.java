package com.example.shortener.repository;

import com.example.shortener.entity.ClickEvent;
import com.example.shortener.entity.ShortUrl;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClickEventRepository extends JpaRepository<ClickEvent, Long> {
  Page<ClickEvent> findByShortUrl(ShortUrl shortUrl, Pageable pageable);
}
