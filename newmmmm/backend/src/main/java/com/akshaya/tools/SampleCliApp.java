package com.akshaya.tools;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class SampleCliApp {
    public static class Booking {
        public String id;
        public String userId;
        public String service;
        public String date;
        public String time;
        public String centre;
        public String status;
        public String createdAt;

        public Booking() {}

        public Booking(String userId, String service, String date, String time, String centre) {
            this.id = "BK-" + UUID.randomUUID().toString().substring(0,8);
            this.userId = userId;
            this.service = service;
            this.date = date;
            this.time = time;
            this.centre = centre;
            this.status = "Confirmed";
            this.createdAt = LocalDateTime.now().toString();
        }

        // CSV: id|userId|service|date|time|centre|status|createdAt
        public String toCsv() {
            return escape(id) + "|" + escape(userId) + "|" + escape(service) + "|" + escape(date) + "|" + escape(time) + "|" + escape(centre) + "|" + escape(status) + "|" + escape(createdAt);
        }

        public static Booking fromCsv(String line) {
            String[] parts = line.split("\\|", -1);
            if (parts.length < 8) return null;
            Booking b = new Booking();
            b.id = unescape(parts[0]);
            b.userId = unescape(parts[1]);
            b.service = unescape(parts[2]);
            b.date = unescape(parts[3]);
            b.time = unescape(parts[4]);
            b.centre = unescape(parts[5]);
            b.status = unescape(parts[6]);
            b.createdAt = unescape(parts[7]);
            return b;
        }

        private static String escape(String s) {
            return s == null ? "" : s.replace("|", "\\|");
        }

        private static String unescape(String s) {
            return s == null ? "" : s.replace("\\|", "|");
        }
    }

    private static final File DATA_FILE = Paths.get(System.getProperty("user.dir"), "backend-data", "bookings.txt").toFile();

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Usage: java -cp <classes> com.akshaya.tools.SampleCliApp add <userId> <service> <date> <time> <centre> | list");
            return;
        }

        String cmd = args[0];
        List<Booking> existing = loadBookings();

        if ("add".equalsIgnoreCase(cmd)) {
            if (args.length < 6) {
                System.out.println("Usage: add <userId> <service> <date> <time> <centre>");
                return;
            }
            Booking b = new Booking(args[1], args[2], args[3], args[4], args[5]);
            existing.add(b);
            saveBookings(existing);
            System.out.println("Added booking: " + b.id);
        } else if ("list".equalsIgnoreCase(cmd)) {
            if (existing.isEmpty()) {
                System.out.println("No bookings found.");
            } else {
                existing.forEach(b -> System.out.printf("%s | %s | %s %s | %s | %s\n", b.id, b.userId, b.date, b.time, b.service, b.centre));
            }
        } else {
            System.out.println("Unknown command: " + cmd);
        }
    }

    private static List<Booking> loadBookings() {
        try {
            List<Booking> list = new ArrayList<>();
            if (!DATA_FILE.exists()) {
                DATA_FILE.getParentFile().mkdirs();
                DATA_FILE.createNewFile();
                return list;
            }
            try (BufferedReader r = new BufferedReader(new FileReader(DATA_FILE))) {
                String line;
                while ((line = r.readLine()) != null) {
                    if (line.trim().isEmpty()) continue;
                    Booking b = Booking.fromCsv(line);
                    if (b != null) list.add(b);
                }
            }
            return list;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private static void saveBookings(List<Booking> list) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Booking b : list) {
                w.write(b.toCsv());
                w.newLine();
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
