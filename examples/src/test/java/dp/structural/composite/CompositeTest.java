package dp.structural.composite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CompositeTest {

    private FolderNode sample() {
        return new FolderNode("root")
                .add(new FileNode("a", 10))
                .add(new FolderNode("sub")
                        .add(new FileNode("b", 20))
                        .add(new FolderNode("deep").add(new FileNode("c", 30))));
    }

    @Test
    void folderSizeIsSumOfAllDescendants() {
        assertEquals(60, sample().size());
    }

    @Test
    void leafAndCompositeShareTheSameInterface() {
        List<FsNode> nodes = List.of(new FileNode("f", 5), new FolderNode("d").add(new FileNode("g", 7)));
        long total = nodes.stream().mapToLong(FsNode::size).sum();
        assertEquals(12, total);
    }

    @Test
    void emptyFolderHasSizeZero() {
        assertEquals(0, new FolderNode("empty").size());
    }

    @Test
    void treeRendersNestedIndentation() {
        String t = sample().tree("");
        assertTrue(t.startsWith("root/ (60 B)\n"));
        assertTrue(t.contains("  sub/ (50 B)\n"));
        assertTrue(t.contains("      c (30 B)\n"));
    }

    @Test
    void sealedRecordVersionComputesTheSame() {
        FsEntry tree = new FsEntry.Folder("root", List.of(
                new FsEntry.File("a", 10),
                new FsEntry.Folder("sub", List.of(
                        new FsEntry.File("b", 20),
                        new FsEntry.Folder("deep", List.of(new FsEntry.File("c", 30)))))));
        assertEquals(60, FsEntry.size(tree));
        assertEquals(3, FsEntry.countFiles(tree));
    }

    @Test
    void beforeVersionNeedsSeparateLoops() {
        BeforeFolder root = new BeforeFolder("root");
        root.files.add(new BeforeFolder.BeforeFile("a", 10));
        BeforeFolder sub = new BeforeFolder("sub");
        sub.files.add(new BeforeFolder.BeforeFile("b", 20));
        root.folders.add(sub);
        assertEquals(30, root.totalSize());
    }
}
