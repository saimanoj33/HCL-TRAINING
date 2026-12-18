/**
 * Topic 1: Java Platform Basics (JDK, JRE, JVM, System properties, CLI arguments).
 */
class JavaPlatformBasics {
    public static void main(String[] args) {
        System.out.println("=== Java Platform Overview ===");
        System.out.println("Java Version : " + System.getProperty("java.version"));
        System.out.println("Java Vendor  : " + System.getProperty("java.vendor"));
        System.out.println("OS Name      : " + System.getProperty("os.name"));
        System.out.println("OS Arch      : " + System.getProperty("os.arch"));
        System.out.println("User Dir     : " + System.getProperty("user.dir"));

        Runtime runtime = Runtime.getRuntime();
        long maxMemoryMb = runtime.maxMemory() / (1024 * 1024);
        long totalMemoryMb = runtime.totalMemory() / (1024 * 1024);
        System.out.println("Processors   : " + runtime.availableProcessors());
        System.out.println("Total Heap   : " + totalMemoryMb + " MB");
        System.out.println("Max Heap     : " + maxMemoryMb + " MB");

        if (args.length > 0) {
            System.out.println("Command-line arguments:");
            for (int i = 0; i < args.length; i++) {
                System.out.println("  args[" + i + "] = " + args[i]);
            }
        } else {
            System.out.println("Tip: Pass CLI args to see them printed.");
        }
    }
}
