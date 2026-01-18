package com.example.autotc.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class ReportGenerator {

    public static class TestReportItem {
        public final String name;
        public final String status;
        public final String details;
        public String screenshotPath;

        public TestReportItem(String name, String status, String details) {
            this.name = name;
            this.status = status;
            this.details = details == null ? "" : details;
        }
    }

    private static String escapeHtml(String s) {
        if (s == null) return "";
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    public static void writeHtmlReport(File file, List<TestReportItem> results) throws Exception {

        long passed = results.stream().filter(r -> r.status.equals("PASS")).count();
        long failed = results.stream().filter(r -> r.status.equals("FAIL")).count();
        long skipped = results.stream().filter(r -> r.status.equals("SKIPPED")).count();

        StringBuilder html = new StringBuilder();
        html.append("<html><head><title>Automation Report</title>");

        // Chart.js
        html.append("<script src=\"https://cdn.jsdelivr.net/npm/chart.js\"></script>");

        // CSS + Dark Mode
        html.append("<style>");

        // Light + Dark mode variables
        html.append(":root {"
                + "--bg: #f4f4f4; --card-bg:#fff; --text:#000;"
                + "--pass:#4CAF50; --fail:#E53935; --skip:#FB8C00;"
                + "}"
                + "[data-theme='dark'] {"
                + "--bg:#121212; --card-bg:#1e1e1e; --text:#fff;"
                + "} ");

        // Global styles
        html.append("body { font-family: Arial; background: var(--bg); color: var(--text); padding: 20px; transition: background .3s,color .3s; }");

        // Sticky toolbar
        html.append(".toolbar { position: sticky; top: 0; background: var(--bg); padding: 15px; z-index: 1000; "
                + "display: flex; justify-content: space-between; align-items: center; border-bottom:2px solid #999; }");

        html.append(".summary { display: flex; gap: 20px; }");
        html.append(".card { padding: 12px 20px; border-radius: 8px; font-size: 18px; font-weight: bold; color: #fff; }");
        html.append(".pass { background: var(--pass); }");
        html.append(".fail { background: var(--fail); }");
        html.append(".skip { background: var(--skip); }");

        // Search box
        html.append("#searchBox {padding:8px; width:250px; font-size:16px;}");

        // Test Rows
        html.append(".test-row { border: 1px solid #444; margin: 12px 0; background: var(--card-bg); border-radius: 6px; overflow:hidden; }");

        html.append(".header { padding: 12px; font-size: 18px; cursor: pointer; "
                + "display: flex; justify-content: space-between; align-items:center;}");

        html.append(".header:hover { background: rgba(255,255,255,0.1); }");

        // Accordion animation container
        html.append(".content { max-height:0; overflow:hidden; padding:0 15px; background:#2a2a2a20;"
                + "transition:max-height .4s ease; }");

        html.append(".content-inner { padding:15px 0; }");

        // Optional screenshot thumbnails
        html.append(".screenshot { width:150px; border:2px solid #666; border-radius:4px; margin-top:10px; cursor:pointer; }");

        html.append("</style>");

        // JavaScript Logic
        html.append("<script>");

        // Accordion toggle
        html.append("function toggle(id){"
                + "var c=document.getElementById(id);"
                + "if(c.style.maxHeight){c.style.maxHeight=null;} else {c.style.maxHeight=c.scrollHeight+'px';}"
                + "} ");

        // Search filter
        html.append("function filterTests(){"
                + "var txt=document.getElementById('searchBox').value.toLowerCase();"
                + "document.querySelectorAll('.test-row').forEach(r=>{"
                + "var name=r.getAttribute('data-name').toLowerCase();"
                + "r.style.display=name.includes(txt)?'block':'none';"
                + "}); }");

        // Dark mode toggle with persistence
        html.append("function toggleTheme(){"
                + "var current=document.body.getAttribute('data-theme');"
                + "var newTheme=current==='dark'?'light':'dark';"
                + "document.body.setAttribute('data-theme',newTheme);"
                + "localStorage.setItem('theme',newTheme); }");

        html.append("window.onload=function(){"
                + "var saved=localStorage.getItem('theme')||'light';"
                + "document.body.setAttribute('data-theme',saved);"
                + "};");

        html.append("</script>");

        html.append("</head><body>");

        // Toolbar: Summary + Search + Dark Mode Button
        html.append("<div class='toolbar'>");

        html.append("<div class='summary'>");
        html.append("<div class='card pass'>Passed: " + passed + "</div>");
        html.append("<div class='card fail'>Failed: " + failed + "</div>");
        html.append("<div class='card skip'>Skipped: " + skipped + "</div>");
        html.append("</div>");

        html.append("<div>");
        html.append("<input id='searchBox' placeholder='Search test...' onkeyup='filterTests()'/>");
        html.append("&nbsp; <button onclick='toggleTheme()'>🌙 / ☀</button>");
        html.append("</div>");

        html.append("</div>"); // toolbar end

        // Chart Section
        html.append("<h2>Execution Summary</h2>");
       // html.append("<div style=\"width: 300px; height: 300px; margin: 20px auto;\">");
        html.append("<canvas id='summaryChart' height='150'></canvas>");

        // Chart Script
        html.append("<script>"
                + "new Chart(document.getElementById('summaryChart'),{"
                + "type:'pie',"
                + "data:{ labels:['Passed','Failed','Skipped'],"
                + "datasets:[{ data:[" + passed + "," + failed + "," + skipped + "], "
                + "backgroundColor:['#4CAF50','#E53935','#FB8C00'] }] },"
                + "options:{responsive:true} });"
                + "</script>");

        // Test Details
        html.append("<h2>Test Details</h2>");

        int index = 0;
        for (TestReportItem r : results) {
            String color =
                    r.status.equals("PASS") ? "var(--pass)" :
                            r.status.equals("FAIL") ? "var(--fail)" :
                                    "var(--skip)";

            html.append("<div class='test-row' data-name='" + r.name + "'>");

            html.append("<div class='header' onclick=\"toggle('c" + index + "')\">");
            html.append("<span>" + r.name + "</span>");
            html.append("<span style='color:" + color + "; font-weight:bold;'>" + r.status + "</span>");
            html.append("</div>");

            html.append("<div class='content' id='c" + index + "'>");
            html.append("<div class='content-inner'>");

            html.append(r.details.isEmpty() ? "No details" : r.details);

            // Screenshot support if details contains path
            if (r.screenshotPath != null && !r.screenshotPath.isEmpty()) {
                html.append("<br><br><img class='screenshot' src='" + r.screenshotPath + "' onclick=\"window.open('" + r.screenshotPath + "')\"/>");
            }

            html.append("</div></div>");

            html.append("</div>");
            index++;
        }

        html.append("</body></html>");

        Files.write(file.toPath(), html.toString().getBytes());
    }

}
