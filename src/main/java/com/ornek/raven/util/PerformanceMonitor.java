package com.ornek.raven.util;

import java.util.HashMap;
import java.util.Map;

public class PerformanceMonitor {
    
    private static final Map<String, Long> timings = new HashMap<>();
    private static final Map<String, Long> startTimes = new HashMap<>();
    private static final Map<String, Integer> callCounts = new HashMap<>();

    public static void startTiming(String name) {
        startTimes.put(name, System.nanoTime());
    }

    public static void endTiming(String name) {
        Long startTime = startTimes.remove(name);
        if (startTime != null) {
            long elapsed = System.nanoTime() - startTime;
            timings.merge(name, elapsed, Long::sum);
            callCounts.merge(name, 1, Integer::sum);
        }
    }

    public static void printStats() {
        System.out.println("========== Performance Stats ==========");
        
        timings.forEach((name, totalTime) -> {
            int calls = callCounts.getOrDefault(name, 1);
            double avgMs = (totalTime / calls) / 1_000_000.0;
            double totalMs = totalTime / 1_000_000.0;
            
            System.out.printf("%s: %.3fms avg (%.3fms total, %d calls)%n", 
                name, avgMs, totalMs, calls);
        });
        
        System.out.println("=======================================");
    }

    public static void reset() {
        timings.clear();
        startTimes.clear();
        callCounts.clear();
    }
}
