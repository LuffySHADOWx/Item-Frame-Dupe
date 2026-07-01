package com.example.addon.utils;

import com.example.addon.ItemFrameDupeAddon;

import java.util.concurrent.TimeUnit;

public final class ThreadUtils {
    private ThreadUtils() {}

    public static void safeSleep(long milliseconds) {
        try {
            TimeUnit.MILLISECONDS.sleep(milliseconds);
        } catch (InterruptedException e) {
            ItemFrameDupeAddon.LOG.warn("Thread sleep interrupted", e);
            Thread.currentThread().interrupt();
        }
    }
}
