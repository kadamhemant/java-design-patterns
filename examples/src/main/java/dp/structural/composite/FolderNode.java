package dp.structural.composite;

import java.util.ArrayList;
import java.util.List;

/**
 * COMPOSITE: a folder holds {@link FsNode} children, which may be files OR
 * other folders. Its operations simply delegate to the children, so the
 * recursion is hidden behind the shared interface.
 */
public class FolderNode implements FsNode {

    private final String name;
    private final List<FsNode> children = new ArrayList<>();

    public FolderNode(String name) {
        this.name = name;
    }

    public FolderNode add(FsNode child) {
        children.add(child);
        return this;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public long size() {
        long total = 0;
        for (FsNode child : children) {
            total += child.size();
        }
        return total;
    }

    @Override
    public String tree(String indent) {
        StringBuilder sb = new StringBuilder(indent).append(name).append("/ (").append(size()).append(" B)\n");
        for (FsNode child : children) {
            sb.append(child.tree(indent + "  "));
        }
        return sb.toString();
    }
}
