package com.baekseok.es_test.search.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.baekseok.es_test.search.domain.model.BookDTO;
import com.baekseok.es_test.search.domain.service.PyToBookArr;

@Controller
public class SearchController {

    private PyToBookArr pyToBookArr;

    public SearchController(PyToBookArr pyToBookArr) {
        this.pyToBookArr = pyToBookArr;
    }

    @GetMapping("/search")
    public String search(@RequestParam(value="keyword", required=false) String keyword, Model model) {
        List<BookDTO> searchResults;

        if (keyword != null && !keyword.isEmpty()) {
            searchResults = pyToBookArr.pyToBookArr("scripts/general_search.py", keyword);
        } else {
            searchResults = Collections.emptyList();
        }

        model.addAttribute("searchResults", searchResults);
        model.addAttribute("keyword", keyword);

        return "search";
    }
}
