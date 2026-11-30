package solutions.season2018;

import solutions.Solution;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class Day4a implements Solution {
    private Set<LogEntry> log;
    private Map<Integer, Integer[]> guardsSleepMinutes;

    @Override
    public String solve(Scanner scan) {
        log = new TreeSet<>();
        guardsSleepMinutes = new HashMap<>();
        while (scan.hasNext()) {
            readInput(scan.nextLine());
        }
        countGuardSleepMinutes();
        return String.valueOf(findLaziestGuard());
    }

    private void readInput(String line) {
        String dateTimePart = line.substring(1, 17);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        LocalDateTime dateTime = LocalDateTime.parse(dateTimePart, formatter);

        LogKind logKind = null;
        if (line.contains("falls asleep")) {
            logKind = LogKind.FALL_ASLEEP;
        } else if (line.contains("wakes up")) {
            logKind = LogKind.WAKE_UP;
        } else if (line.contains("begins shift")) {
            logKind = LogKind.GUARD_CHANGE;
        }

        Integer guardId = null;
        if (logKind.equals(LogKind.GUARD_CHANGE)) {
            String idPart = line.substring(line.indexOf("#") + 1);
            idPart = idPart.substring(0, idPart.indexOf(' '));
            guardId = Integer.parseInt(idPart);
        }

        log.add(new LogEntry(dateTime, logKind, guardId));
    }

    private int findLaziestGuard() {
        int laziestGuard = 0;
        int laziestMinute = 0;
        int maxSum = 0;
        for (Integer guardId : guardsSleepMinutes.keySet()) {
            int localMaxMinute = 0;
            int sum = 0;

            for (int i = 0; i < 60; i++) {
                int minuteVal = guardsSleepMinutes.get(guardId)[i];
                sum += minuteVal;
                if (minuteVal > guardsSleepMinutes.get(guardId)[localMaxMinute]) {
                    localMaxMinute = i;
                }
            }

            if (sum > maxSum) {
                maxSum = sum;
                laziestGuard = guardId;
                laziestMinute = localMaxMinute;
            }
        }
        return laziestGuard * laziestMinute;
    }

    private void countGuardSleepMinutes() {
        Integer guardId = null;
        boolean sleeping = false;
        int lastMinute = 0;

        for (LogEntry logEntry : log) {
            if (sleeping) {
                while (lastMinute < logEntry.getDateTime().getMinute()) {
                    guardsSleepMinutes.get(guardId)[lastMinute]++;
                    lastMinute = lastMinute + 1;
                }
            }

            lastMinute = logEntry.getDateTime().getMinute();

            if (logEntry.getLogKind().equals(LogKind.GUARD_CHANGE)) {
                guardId = logEntry.getGuardId();
                if (!guardsSleepMinutes.containsKey(guardId)) {
                    guardsSleepMinutes.put(guardId, new Integer[60]);
                    for (int i = 0; i < 60; i++) {
                        guardsSleepMinutes.get(guardId)[i] = 0;
                    }
                }
            } else if (logEntry.getLogKind().equals(LogKind.WAKE_UP)) {
                sleeping = false;
            } else if (logEntry.getLogKind().equals(LogKind.FALL_ASLEEP)) {
                sleeping = true;
            }
        }
    }

    private enum LogKind {
        GUARD_CHANGE,
        WAKE_UP,
        FALL_ASLEEP
    }

    private static class LogEntry implements Comparable<LogEntry> {
        private LocalDateTime dateTime;
        private Integer guardId;
        private LogKind logKind;

        LogEntry(LocalDateTime dateTime, LogKind logKind, Integer guardId) {
            this.dateTime = dateTime;
            this.logKind = logKind;
            this.guardId = guardId;
        }

        LocalDateTime getDateTime() {
            return dateTime;
        }

        Integer getGuardId() {
            return guardId;
        }

        LogKind getLogKind() {
            return logKind;
        }

        @Override
        public int compareTo(LogEntry other) {
            return dateTime.compareTo(other.dateTime);
        }
    }
}