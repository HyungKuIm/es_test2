package com.baekseok.es_test.search.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.baekseok.es_test.search.domain.model.BookDTO;
import com.baekseok.es_test.search.domain.service.PyToBookArr;

@RestController
@RequestMapping(path = "/api/search", produces = MediaType.APPLICATION_JSON_VALUE)
public class SearchRestController {
	private PyToBookArr pyToBookArr;

    public SearchRestController(PyToBookArr pyToBookArr) {
        this.pyToBookArr = pyToBookArr;
    }
    
    @GetMapping
    public List<BookDTO> search(@RequestParam(value="keyword", required=false) String keyword) {
    	List<BookDTO> searchResults;

        if (keyword != null && !keyword.isEmpty()) {
            searchResults = pyToBookArr.pyToBookArr("scripts/general_search.py", keyword);
        } else {
            searchResults = Collections.emptyList();
        }
        
        return searchResults;
    }

}
