package com.example.shortener;

import com.example.shortener.dto.CreateUrlRequest;
import com.example.shortener.dto.CreateUrlResponse;
import com.example.shortener.repository.ClickEventRepository;
import com.example.shortener.repository.ShortUrlRepository;
import com.example.shortener.service.CodeGenerator;
import com.example.shortener.service.UrlService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.assertj.core.api.Assertions.assertThat;

public class UrlServiceTest {
  @Test
  void create_generatesShortUrl() {
    var repo = Mockito.mock(ShortUrlRepository.class);
    var clickRepo = Mockito.mock(ClickEventRepository.class);
    Mockito.when(repo.existsByCode(Mockito.anyString())).thenReturn(false);
    var gen = new CodeGenerator(repo);
    var svc = new UrlService(repo, clickRepo, gen);

    var req = new CreateUrlRequest();
    req.setLongUrl("https://example.com");

    CreateUrlResponse res = svc.create(req);
    assertThat(res.getCode()).isNotBlank();
    assertThat(res.getShortUrl()).contains("/r/");
  }
}
