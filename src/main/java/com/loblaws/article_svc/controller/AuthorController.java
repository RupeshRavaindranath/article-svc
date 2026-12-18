package com.loblaws.article_svc.controller;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.loblaws.article_svc.service.AuthorService;

import lombok.Value;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/author")
@Value
@Slf4j
public class AuthorController {

	private final AuthorService service; 
	
	@GetMapping("/{authorName}/history")
	public List<String> getAuthorHistory(@PathVariable("authorName") String authorName) {
		log.info("Calling getAuthorHistory service for search of authorName={}", authorName);
		return service.getAuthorHistory(URLEncoder.encode(authorName, StandardCharsets.UTF_8));
	}
	
}
