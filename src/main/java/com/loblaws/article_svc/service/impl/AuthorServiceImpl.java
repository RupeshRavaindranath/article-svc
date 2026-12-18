package com.loblaws.article_svc.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import com.loblaws.article_svc.service.AuthorService;
import com.loblaws.article_svc.util.RestClientUtil;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.JsonNode;

@Service
@Slf4j
public class AuthorServiceImpl implements AuthorService {

	private static final String USERNAME = "username";
	private static final String DATA = "data";
	@Autowired
	@Qualifier("restAuthorClient")
	private RestClient restAuthorClient;

	@Override
	public List<String> getAuthorHistory(String encodedAuthorName) {
		var history = new ArrayList<String>();
		JsonNode articleUsersJsonRes = RestClientUtil.invokeGetApi(restAuthorClient, "/article_users",
				MultiValueMap.fromSingleValue(Map.of(USERNAME, encodedAuthorName)), -1);
		if (!articleUsersJsonRes.isNull() && !articleUsersJsonRes.get(DATA).isEmpty()) {
			JsonNode articleData = articleUsersJsonRes.get(DATA);
			if (articleData.isArray()) {
				String about = articleData.get(0).get("about").asString("");
				if (!about.isBlank()) {
					history.add(about);
				}
			}
		} else {
			log.warn("Incorrect articleusers data");
		}
		articleUsersJsonRes = RestClientUtil.invokeGetApi(restAuthorClient, "/articles",
				MultiValueMap.fromSingleValue(Map.of("author", encodedAuthorName)), 1);
		var pageCount = articleUsersJsonRes.get("total_pages").asInt(0);
		if(pageCount < 1) {
			log.warn("Getting incorrect page count={}", pageCount);
			return history;
		}
		for(int currentPage = 1; currentPage <= pageCount; currentPage++) {
			if(currentPage != 1) {
				articleUsersJsonRes = RestClientUtil.invokeGetApi(restAuthorClient, "/articles",
						MultiValueMap.fromSingleValue(Map.of("author", encodedAuthorName)), currentPage);
			}
			if (!articleUsersJsonRes.isNull() && !articleUsersJsonRes.get(DATA).isEmpty()) {
				JsonNode articleData = articleUsersJsonRes.get(DATA);
				if (articleData.isArray()) {
					String title  = articleData.get(0).get("title").asString("");
					if (!title .isBlank()) {
						history.add(title);
					}
					String storyTitle  = articleData.get(0).get("story_title").asString("");
					if (!storyTitle.isBlank()) {
						history.add(storyTitle);
					}
				}
			}
		}
		log.info("returning history with count={}", history.size());
		return history;
	}

}
