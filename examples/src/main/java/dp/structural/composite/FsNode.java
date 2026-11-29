package dp.structural.composite;

/**
 * COMPONENT: the common interface for leaves (files) and composites (folders).
 * Clients call these methods without caring which kind they hold.
 */
public interface FsNode {

    String name();

    long size();

    /** Renders this node (and everything below it) as an indented tree. */
    String tree(String indent);
}
