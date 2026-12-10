package com.libwiki.collector;

public record GitFileData(
        String path,
        String changeType,
        int additions,
        int deletions
) {}
