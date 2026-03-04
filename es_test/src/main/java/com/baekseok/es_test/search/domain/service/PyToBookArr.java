package com.baekseok.es_test.search.domain.service;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import com.baekseok.es_test.search.domain.model.BookDTO;

@Service
public class PyToBookArr {

    private PythonRead pythonRead;

    public PyToBookArr(PythonRead pythonRead) {
        this.pythonRead = pythonRead;
    }

    public ArrayList<BookDTO> pyToBookArr(String pyName, String arg) {
        ArrayList<BookDTO> arrbdto = new ArrayList<>();

        try {
            JSONArray jsonArry = pythonRead.pythonRead(pyName, arg);

            for (int i = 0; i < jsonArry.length(); i++) {
                BookDTO bdto = new BookDTO();
                JSONObject obj = jsonArry.getJSONObject(i);
                Integer bookId = obj.optInt("id", 0);
                bdto.setId(bookId);
                bdto.setTitle(obj.optString("title", "N/A"));
                bdto.setPrice(obj.optInt("price", 0));

                arrbdto.add(bdto);

            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return arrbdto;
    }
}
