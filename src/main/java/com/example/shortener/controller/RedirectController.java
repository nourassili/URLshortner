package com.example.shortener.controller;

import com.example.shortener.service.UrlService;
import com.example.shortener.util.IpUtils;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RedirectController {
  private final UrlService urlService;

  @GetMapping("/r/{code}")
  public ResponseEntity<Void> redirect(@PathVariable String code, HttpServletRequest request) {
    String target = urlService.resolveAndTrack(code, IpUtils.clientIp(request), request.getHeader("User-Agent"));
    return ResponseEntity.status(302).header(HttpHeaders.LOCATION, target).build();
  }
}
