package io.github.lihasnekocookie.main;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import io.github.lihasnekocookie.common.ParseItem;
import io.github.lihasnekocookie.protocol.ApduFrame;
import io.github.lihasnekocookie.protocol.ProtocolParser;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 本地 Web 报文解析服务
 */
public class WebServer {

    public static void main(String[] args) throws IOException {
        int port = 38721;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", new IndexHandler());
        server.createContext("/parse", new ParseHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("报文解析服务已启动: http://localhost:" + port);
    }

    /**
     * 首页 - 提供 HTML 页面
     */
    static class IndexHandler implements HttpHandler {

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String html = "<!DOCTYPE html>\n" +
                    "<html lang=\"zh\">\n" +
                    "<head>\n" +
                    "<meta charset=\"UTF-8\">\n" +
                    "<meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n" +
                    "<title>云快充报文解析工具</title>\n" +
                    "<style>\n" +
                    "  * { margin:0; padding:0; box-sizing:border-box; }\n" +
                    "  body { font-family: 'Microsoft YaHei', 'PingFang SC', sans-serif; background: #f0f2f5; min-height:100vh; }\n" +
                    "  .header { background: linear-gradient(135deg, #1a73e8, #0d47a1); color:#fff; padding:24px 0; text-align:center; box-shadow: 0 2px 8px rgba(0,0,0,0.15); }\n"
                    +
                    "  .header h1 { font-size:22px; font-weight:600; letter-spacing:1px; }\n" +
                    "  .header p { font-size:13px; opacity:0.85; margin-top:6px; }\n" +
                    "  .container { max-width:960px; margin:24px auto; padding:0 16px; }\n" +
                    "  .card { background:#fff; border-radius:8px; padding:24px; margin-bottom:20px; box-shadow:0 1px 4px rgba(0,0,0,0.08); }\n"
                    +
                    "  .card-title { font-size:15px; font-weight:600; color:#333; margin-bottom:12px; border-left:3px solid #1a73e8; padding-left:10px; }\n"
                    +
                    "  textarea { width:100%; height:160px; border:1px solid #d0d5dd; border-radius:6px; padding:12px; font-family:'Consolas','Courier New',monospace; font-size:13px; resize:vertical; outline:none; transition:border .2s; }\n"
                    +
                    "  textarea:focus { border-color:#1a73e8; box-shadow:0 0 0 3px rgba(26,115,232,0.12); }\n" +
                    "  .hint { display:none; }\n" +
                    "  .btn-row { margin-top:14px; display:flex; gap:10px; }\n" +
                    "  .btn { padding:10px 28px; border:none; border-radius:6px; font-size:14px; font-weight:500; cursor:pointer; transition:all .2s; }\n"
                    +
                    "  .btn-primary { background:#1a73e8; color:#fff; }\n" +
                    "  .btn-primary:hover { background:#1557b0; }\n" +
                    "  .btn-outline { background:#fff; color:#1a73e8; border:1px solid #1a73e8; }\n" +
                    "  .btn-outline:hover { background:#e8f0fe; }\n" +
                    "  #result { display:none; }\n" +
                    "  #result table { width:100%; border-collapse:collapse; font-size:13px; }\n" +
                    "  #result th { background:#f5f7fa; color:#555; font-weight:600; padding:8px 12px; text-align:left; border-bottom:2px solid #e0e4ea; }\n"
                    +
                    "  #result td { padding:8px 12px; border-bottom:1px solid #f0f0f0; }\n" +
                    "  #result tr:hover td { background:#fafbfc; }\n" +
                    "  .field { color:#555; white-space:nowrap; }\n" +
                    "  .value { color:#111; word-break:break-all; }\n" +
                    "  .badge { display:inline-block; padding:2px 10px; border-radius:12px; font-size:12px; font-weight:500; }\n" +
                    "  .badge-ok { background:#e6f7e6; color:#1a7d36; }\n" +
                    "  .badge-fail { background:#fde8e8; color:#c5221f; }\n" +
                    "  .error { color:#c5221f; padding:12px; background:#fde8e8; border-radius:6px; font-size:13px; }\n" +
                    "  .section-title { font-size:14px; font-weight:600; color:#333; margin:16px 0 8px 0; padding-left:8px; border-left:3px solid #34a853; }\n"
                    +
                    "  .loading { text-align:center; padding:30px; color:#888; font-size:14px; }\n" +
                    "</style>\n" +
                    "</head>\n" +
                    "<body>\n" +
                    "<div class=\"header\">\n" +
                    "  <h1>云快充 V2.0 报文解析工具</h1>\n" +
                    "</div>\n" +
                    "<div class=\"container\">\n" +
                    "  <div class=\"card\">\n" +
                    "    <div class=\"card-title\">输入报文</div>\n" +
                    "    <textarea id=\"input\" placeholder=\"\"></textarea>\n" +
                    "    <div class=\"hint\">支持 0x68 开头的完整帧报文，自动过滤空格、逗号、0x 前缀等分隔符</div>\n" +
                    "    <div class=\"btn-row\">\n" +
                    "      <button class=\"btn btn-primary\" onclick=\"doParse()\">解析报文</button>\n" +
                    "      <button class=\"btn btn-outline\" onclick=\"doClear()\">清空</button>\n" +
                    "    </div>\n" +
                    "  </div>\n" +
                    "  <div class=\"card\" id=\"result\"></div>\n" +
                    "</div>\n" +
                    "<script>\n" +
                    "  document.getElementById('input').addEventListener('keydown', function(e) {\n" +
                    "    if (e.ctrlKey && e.key === 'Enter') doParse();\n" +
                    "  });\n" +
                    "\n" +
                    "  function doParse() {\n" +
                    "    var raw = document.getElementById('input').value.trim();\n" +
                    "    if (!raw) { alert('请先输入报文'); return; }\n" +
                    "    var resultDiv = document.getElementById('result');\n" +
                    "    resultDiv.style.display = 'block';\n" +
                    "    resultDiv.innerHTML = '<div class=\"loading\">解析中...</div>';\n" +
                    "\n" +
                    "    fetch('/parse', { method:'POST', body:raw })\n" +
                    "      .then(function(r) { return r.json(); })\n" +
                    "      .then(function(data) {\n" +
                    "        if (data.error) {\n" +
                    "          resultDiv.innerHTML = '<div class=\"error\">' + escapeHtml(data.error) + '</div>';\n" +
                    "          return;\n" +
                    "        }\n" +
                    "        var html = '<div class=\"section-title\">帧头信息</div>';\n" +
                    "        html += buildTable(data.header);\n" +
                    "        html += '<div class=\"section-title\">消息体 - ' + escapeHtml(data.frameType) + '</div>';\n" +
                    "        html += buildTable(data.body);\n" +
                    "        resultDiv.innerHTML = html;\n" +
                    "      })\n" +
                    "      .catch(function(e) {\n" +
                    "        resultDiv.innerHTML = '<div class=\"error\">请求失败: ' + escapeHtml(e.message) + '</div>';\n" +
                    "      });\n" +
                    "  }\n" +
                    "\n" +
                    "  function buildTable(items) {\n" +
                    "    if (!items || items.length === 0) return '<div style=\"color:#888;padding:8px 0;\">(无数据)</div>';\n" +
                    "    var t = '<table><thead><tr><th>字段</th><th>值</th></tr></thead><tbody>';\n" +
                    "    for (var i = 0; i < items.length; i++) {\n" +
                    "      t += '<tr><td class=\"field\">' + escapeHtml(items[i].fieldName) + '</td><td class=\"value\">' + escapeHtml(items[i].value) + '</td></tr>';\n"
                    +
                    "    }\n" +
                    "    t += '</tbody></table>';\n" +
                    "    return t;\n" +
                    "  }\n" +
                    "\n" +
                    "  function doClear() {\n" +
                    "    document.getElementById('input').value = '';\n" +
                    "    document.getElementById('result').style.display = 'none';\n" +
                    "    document.getElementById('result').innerHTML = '';\n" +
                    "  }\n" +
                    "\n" +
                    "  function escapeHtml(s) {\n" +
                    "    return String(s).replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;').replace(/\"/g,'&quot;');\n" +
                    "  }\n" +
                    "</script>\n" +
                    "</body>\n" +
                    "</html>";
            byte[] bytes = html.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        }

    }

    /**
     * 解析接口 - 接收报文返回 JSON
     */
    static class ParseHandler implements HttpHandler {

        private static String escapeJson(String s) {
            if (s == null) {
                return "";
            }
            return s.replace("\\", "\\\\").replace("\"", "\\\"")
                    .replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t");
        }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            if (!"POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                sendJson(exchange, 405, "{\"error\":\"仅支持 POST 请求\"}");
                return;
            }
            byte[] body = readAllBytes(exchange.getRequestBody());
            String raw = new String(body, StandardCharsets.UTF_8).trim();
            if (raw.isEmpty()) {
                sendJson(exchange, 400, "{\"error\":\"报文不能为空\"}");
                return;
            }
            try {
                ApduFrame frame = ProtocolParser.parse(raw);

                StringBuilder json = new StringBuilder();
                json.append("{");
                json.append("\"frameType\":\"").append(escapeJson(frame.getFrameType().getName()))
                        .append(" - ").append(frame.getFrameType().isUpstream() ? "上行" : "下行").append("\",");
                json.append("\"header\":[");
                List<ParseItem> headerItems = new java.util.ArrayList<>();
                headerItems.add(frame.getHeaderSummary());
                headerItems.add(frame.getCrcSummary());
                appendItems(json, headerItems);
                json.append("],");
                json.append("\"body\":[");
                appendItems(json, frame.parseBody());
                json.append("]");
                json.append("}");
                sendJson(exchange, 200, json.toString());
            } catch (Exception e) {
                sendJson(exchange, 400, "{\"error\":\"" + escapeJson(e.getMessage()) + "\"}");
            }
        }

        private void appendItems(StringBuilder sb, List<ParseItem> items) {
            boolean first = true;
            for (ParseItem item : items) {
                if (!first) {
                    sb.append(",");
                }
                first = false;
                sb.append("{\"fieldName\":\"").append(escapeJson(item.getFieldName()))
                        .append("\",\"value\":\"").append(escapeJson(item.getValue())).append("\"}");
            }
        }

        private void sendJson(HttpExchange exchange, int code, String json) throws IOException {
            byte[] bytes = json.getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
            exchange.sendResponseHeaders(code, bytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        }

        private byte[] readAllBytes(java.io.InputStream in) throws IOException {
            java.io.ByteArrayOutputStream buf = new java.io.ByteArrayOutputStream();
            byte[] tmp = new byte[4096];
            int n;
            while ((n = in.read(tmp)) != -1) {
                buf.write(tmp, 0, n);
            }
            return buf.toByteArray();
        }

    }

}
