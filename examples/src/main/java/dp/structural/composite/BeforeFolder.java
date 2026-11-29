package dp.structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * BEFORE: files and folders are different types, so every operation needs
 * two loops (and a recursive call just for folders).
 *
 * A folder cannot be treated like a file, so the client must always know
 * which one it holds, and every new operation (count, print, search...)
 * repeats this branching.
 */
public class BeforeFolder {

    public record BeforeFile(String name, long size) {}

    public final String name;
    public final List<BeforeFile> files = new ArrayList<>();
    public final List<BeforeFolder> folders = new ArrayList<>();

    public BeforeFolder(String name) {
        this.name = name;
    }

    public long totalSize() {
        long total = 0;
        for (BeforeFile f : files) {
            total += f.size();
        }
        for (BeforeFolder sub : folders) {
            total += sub.totalSize();
        }
        return total;
    }
}
