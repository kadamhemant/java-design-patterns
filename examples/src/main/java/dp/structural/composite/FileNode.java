package dp.structural.composite;

/** LEAF: a file has a size and no children. */
public class FileNode implements FsNode {

    private final String name;
    private final long size;

    public FileNode(String name, long size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public String name() {
        return name;
    }

    @Override
    public long size() {
        return size;
    }

    @Override
    public String tree(String indent) {
        return indent + name + " (" + size + " B)\n";
    }
}
