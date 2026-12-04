package com.datajpa.learning.design.patterns;

public record ReportOptions(String title, int maxRows) {
    public ReportOptions {
        if (title == null || title.isBlank() || maxRows <= 0) {
            throw new IllegalArgumentException("Title required; maxRows must be positive");
        }
        title = title.trim();
    }

    public static Builder builder() { return new Builder(); }

    // Mutable, intended for local use; do not share between requests/threads.
    public static final class Builder {
        private String title;
        private int maxRows = 100;

        public Builder title(String title) { this.title = title; return this; }
        public Builder maxRows(int maxRows) { this.maxRows = maxRows; return this; }
        public ReportOptions build() { return new ReportOptions(title, maxRows); }
    }
}
