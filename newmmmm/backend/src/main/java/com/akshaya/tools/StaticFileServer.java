package com.akshaya.tools;

import com.sun.net.httpserver.Headers;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.URLConnection;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.concurrent.Executors;

public class StaticFileServer {
    public static void main(String[] args) throws Exception {
        int port = 5500;
        String root = ".";
        if (args.length >= 1) root = args[0];
        if (args.length >= 2) port = Integer.parseInt(args[1]);

        Path rootPath = Paths.get(root).toAbsolutePath().normalize();
        if (!Files.exists(rootPath) || !Files.isDirectory(rootPath)) {
            System.err.println("Root path doesn't exist or is not a directory: " + rootPath);
            System.exit(2);
        }

        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", new FileHandler(rootPath));
        server.setExecutor(Executors.newFixedThreadPool(4));
        server.start();
        System.out.println("StaticFileServer serving " + rootPath + " on http://localhost:" + port + "/");
    }

    static class FileHandler implements HttpHandler {
        private final Path root;

        FileHandler(Path root) { this.root = root; }

        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String req = exchange.getRequestURI().getPath();
            if (req == null || req.equals("/")) req = "/index.html";
            // prevent path traversal
            Path resolved = root.resolve(req.substring(1)).normalize();
            if (!resolved.startsWith(root) || !Files.exists(resolved) || Files.isDirectory(resolved)) {
                // try to serve index.html for directories
                if (Files.isDirectory(resolved)) {
                    resolved = resolved.resolve("index.html");
                }
            }

            if (!resolved.startsWith(root) || !Files.exists(resolved) || Files.isDirectory(resolved)) {
                byte[] notFound = "404 Not Found".getBytes();
                exchange.sendResponseHeaders(404, notFound.length);
                try (OutputStream os = exchange.getResponseBody()) { os.write(notFound); }
                return;
            }

            String mime = URLConnection.guessContentTypeFromName(resolved.toString());
            if (mime == null) mime = "application/octet-stream";
            Headers h = exchange.getResponseHeaders();
            h.set("Content-Type", mime + "; charset=utf-8");

            long len = Files.size(resolved);
            exchange.sendResponseHeaders(200, len);
            try (OutputStream os = exchange.getResponseBody(); InputStream is = Files.newInputStream(resolved)) {
                byte[] buf = new byte[8192];
                int r;
                while ((r = is.read(buf)) != -1) os.write(buf, 0, r);
            }
        }
    }
}
