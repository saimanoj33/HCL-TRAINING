/**
 * Topic 9: Memory Management (Stack vs Heap, String Pool, GC Eligibility).
 */
class MemoryManagement {
    static class SampleObject {
        private final String label;

        SampleObject(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    public static void main(String[] args) {
        // String literal goes to String Pool; new String creates a distinct Heap object
        String s1 = "Training";
        String s2 = "Training";
        String s3 = new String("Training");

        System.out.println("s1 == s2 (pool)        : " + (s1 == s2));
        System.out.println("s1 == s3 (pool vs heap): " + (s1 == s3));
        System.out.println("s1.equals(s3)          : " + s1.equals(s3));
        System.out.println("s1 == s3.intern()      : " + (s1 == s3.intern()));

        // Heap object reference reassignment makes prior object eligible for GC
        SampleObject obj = new SampleObject("First Instance");
        System.out.println("Active object: " + obj);
        obj = new SampleObject("Second Instance");
        System.out.println("Reassigned   : " + obj);

        Runtime rt = Runtime.getRuntime();
        long usedMb = (rt.totalMemory() - rt.freeMemory()) / (1024 * 1024);
        long freeMb = rt.freeMemory() / (1024 * 1024);
        System.out.println("Approx Heap Used: " + usedMb + " MB | Free: " + freeMb + " MB");
    }
}
