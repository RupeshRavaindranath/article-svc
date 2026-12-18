package com.loblaws.article_svc.util;

import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.JsonNode;

/**
 * 
 */
@Slf4j
public class RestClientUtil {

	private RestClientUtil() {
		
	}
	
	public static JsonNode invokeGetApi(RestClient restAuthorClient, String path, MultiValueMap<String, String> multiValueMap, Integer pageNumber) {
		log.info("Calling invokeGetApi start");
		var response = restAuthorClient.get().uri(path, reqUriBuilder -> {
			var uriBuilder = reqUriBuilder.queryParams(multiValueMap);
			if (pageNumber != null) {
				uriBuilder = uriBuilder.queryParam("page", pageNumber);
			}
			return uriBuilder.build();
		}).retrieve().body(JsonNode.class);
		log.info("Calling invokeGetApi end");
		return response;
	}
}
