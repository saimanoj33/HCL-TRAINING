import java.util.ArrayList;
import java.util.List;

/**
 * Topic 8: Generics (Generic Classes, Methods, Bounded Types, Wildcards).
 */
class Generics {
    static class Box<T> {
        private T value;

        public Box(T value) {
            this.value = value;
        }

        public T getValue() {
            return value;
        }

        public void setValue(T value) {
            this.value = value;
        }
    }

    // Bounded generic method
    static <T extends Number> double sumNumbers(List<T> numbers) {
        double sum = 0.0;
        for (T num : numbers) {
            sum += num.doubleValue();
        }
        return sum;
    }

    // Upper-bounded wildcard (producer)
    static void printNumbers(List<? extends Number> list) {
        for (Number n : list) {
            System.out.print(n + " ");
        }
        System.out.println();
    }

    // Lower-bounded wildcard (consumer)
    static void addDefaultIds(List<? super Integer> list) {
        list.add(101);
        list.add(102);
    }

    public static void main(String[] args) {
        Box<String> labelBox = new Box<>("Java Generics");
        System.out.println("Box contains: " + labelBox.getValue());

        List<Integer> ints = new ArrayList<>(List.of(10, 20, 30));
        List<Double> doubles = List.of(2.5, 3.5, 4.0);

        System.out.println("Sum of ints   : " + sumNumbers(ints));
        System.out.println("Sum of doubles: " + sumNumbers(doubles));

        printNumbers(doubles);
        addDefaultIds(ints);
        System.out.println("After addDefaultIds: " + ints);
    }
}
