package com.example.autotc.service;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class PageFetcher {

    private static final int TIMEOUT_MS = 10000;
    private static final String USER_AGENT = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7)";

    public Document fetch(String url) throws Exception {
        return Jsoup.connect(url).userAgent(USER_AGENT).timeout(TIMEOUT_MS).followRedirects(true).get();
    }

    public String fetchHtml(String url) throws Exception {
        Document doc = fetch(url);
        return doc.html();
    }
}
