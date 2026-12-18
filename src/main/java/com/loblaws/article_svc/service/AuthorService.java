package com.loblaws.article_svc.service;

import java.util.List;

public interface AuthorService {

	List<String> getAuthorHistory(String encodedAuthorName);

}
