package dp.structural.composite;

import java.util.List;

/**
 * Client: builds a small file system and treats files and folders uniformly.
 *
 * Run: {@code mvn -q compile exec:java -Dexec.mainClass=dp.structural.composite.Demo}
 */
public class Demo {

    public static void main(String[] args) {
        System.out.println("=== BEFORE: files and folders are different types ===");
        BeforeFolder docs = new BeforeFolder("docs");
        docs.files.add(new BeforeFolder.BeforeFile("cv.pdf", 120));
        BeforeFolder sub = new BeforeFolder("taxes");
        sub.files.add(new BeforeFolder.BeforeFile("2024.pdf", 300));
        docs.folders.add(sub);
        System.out.println("  total size = " + docs.totalSize() + "   <-- two loops + recursion, per operation");

        System.out.println();
        System.out.println("=== AFTER: Composite, one interface for both ===");
        FolderNode root = new FolderNode("home")
                .add(new FileNode("notes.txt", 40))
                .add(new FolderNode("docs")
                        .add(new FileNode("cv.pdf", 120))
                        .add(new FolderNode("taxes").add(new FileNode("2024.pdf", 300))))
                .add(new FolderNode("empty"));
        System.out.print(root.tree("  "));
        FsNode file = new FileNode("single.bin", 7);
        System.out.println("  size(file)   = " + file.size() + "   <-- a leaf and a whole tree answer the same call");
        System.out.println("  size(root)   = " + root.size());

        System.out.println();
        System.out.println("=== MODERN JAVA: sealed interface + records + switch ===");
        FsEntry tree = new FsEntry.Folder("home", List.of(
                new FsEntry.File("notes.txt", 40),
                new FsEntry.Folder("docs", List.of(
                        new FsEntry.File("cv.pdf", 120),
                        new FsEntry.File("2024.pdf", 300)))));
        System.out.println("  size = " + FsEntry.size(tree) + ", files = " + FsEntry.countFiles(tree));
    }
}
