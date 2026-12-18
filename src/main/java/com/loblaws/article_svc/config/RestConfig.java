package com.loblaws.article_svc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestConfig {

	@Bean
	RestClient restAuthorClient() {
		return RestClient.builder().baseUrl("https://jsonmock.hackerrank.com/api").build();
	}
}
