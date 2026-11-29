package dp.structural.composite;

import java.util.List;

/**
 * Modern Java twist: a Composite as a sealed interface plus records.
 *
 * The set of node types is closed and visible in one place, and operations
 * are written as a pattern-matching {@code switch} that the compiler checks
 * for exhaustiveness, with no visitor boilerplate.
 */
public sealed interface FsEntry {

    record File(String name, long size) implements FsEntry {}

    record Folder(String name, List<FsEntry> children) implements FsEntry {}

    static long size(FsEntry entry) {
        return switch (entry) {
            case File f -> f.size();
            case Folder d -> d.children().stream().mapToLong(FsEntry::size).sum();
        };
    }

    static int countFiles(FsEntry entry) {
        return switch (entry) {
            case File f -> 1;
            case Folder d -> d.children().stream().mapToInt(FsEntry::countFiles).sum();
        };
    }
}
