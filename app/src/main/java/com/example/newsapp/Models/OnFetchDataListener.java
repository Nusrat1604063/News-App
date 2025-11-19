package com.example.newsapp.Models;

import java.util.List;

public interface OnFetchDataListener<NewsAPiResponse> {

    void onFetchData(List<NewsHeadlines> list, String message);
    void onError(String message);
}
