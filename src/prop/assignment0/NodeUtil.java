package prop.assignment0;

public final class NodeUtil {
    private NodeUtil() {}

    public static void line(StringBuilder builder, int tabs, Object text) {
        builder.append("\t".repeat(tabs) + text + "\n");
    }
}
