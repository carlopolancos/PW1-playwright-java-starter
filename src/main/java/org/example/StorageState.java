package org.example;

import java.util.List;

public record StorageState (List<Cookie> cookies, List<Origin> origins) {

    public record Cookie() {
    }

    public record Origin(String origin, List<LocalStorageItem> localStorage) {
    }

    public record LocalStorageItem (String name, String value) {
    }
}
