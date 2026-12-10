
package com.libwiki.collector;

import java.time.Instant;
import java.util.List;

public record GitCommitData(
        String hash,
        String repository,
        String author,
        Instant date,
        String message,
        String ticket,
        List<GitFileData> files
) {}
