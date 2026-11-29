// One real-world JDK (or Spring) example per pattern, keyed by slug.
// Kept here (not in MDX frontmatter) so the cheatsheet needs no content edits.
export const JDK_EXAMPLES: Record<string, string> = {
  singleton: 'Runtime.getRuntime(); Spring beans (singleton scope by default)',
  'factory-method': 'Collection.iterator(); Calendar.getInstance(); List.of(...)',
  builder: 'StringBuilder; HttpRequest.newBuilder(); ProcessBuilder',
  prototype: 'Object.clone(); new ArrayList<>(other); Spring prototype-scoped beans',
  'abstract-factory': 'DocumentBuilderFactory / TransformerFactory; JDBC Connection creating Statements',
  adapter: 'Arrays.asList(array); InputStreamReader (InputStream to Reader)',
  decorator: 'new BufferedInputStream(new GZIPInputStream(...)); Collections.unmodifiableList',
  facade: 'SLF4J LoggerFactory; Executors; Spring JdbcTemplate',
  proxy: 'java.lang.reflect.Proxy; Spring @Transactional; Hibernate lazy loading',
  composite: 'java.awt.Container holding Components; org.w3c.dom.Node trees',
  bridge: 'JDBC (Connection/Statement API over vendor drivers); SLF4J over Logback/Log4j',
  flyweight: 'Integer.valueOf(-128..127) cache; String pool / intern()',
  strategy: 'Comparator passed to List.sort(); RejectedExecutionHandler',
  observer: 'PropertyChangeListener; Swing ActionListener; Flow.Publisher',
  'template-method': 'HttpServlet.service() calling doGet/doPost; AbstractList',
  command: 'Runnable / Callable submitted to an ExecutorService; Swing Action; UndoableEdit',
  iterator: 'java.util.Iterator and the enhanced for loop; ResultSet; Scanner',
  state: 'Thread.State lifecycle; CompletableFuture states; Spring Statemachine',
  'chain-of-responsibility': 'Servlet FilterChain; java.util.logging handlers; try/catch chain',
  mediator: 'Spring ApplicationEventPublisher; Spring MVC DispatcherServlet; Guava EventBus',
  memento: 'Serializable + ObjectOutputStream; JDBC Connection.setSavepoint(); Swing StateEdit',
  visitor: 'Files.walkFileTree(FileVisitor); javax.lang.model ElementVisitor',
  interpreter: 'java.util.regex.Pattern; Spring SpEL; java.text.MessageFormat',
};

/** Returns the JDK example for a slug (empty string if unknown). */
export function jdkExample(slug: string): string {
  return JDK_EXAMPLES[slug] ?? '';
}
