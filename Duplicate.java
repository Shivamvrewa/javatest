
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Duplicate {

    public static void main(String[] args) {

        List<Integer> arr = Arrays.asList(1, 5, 4, 6, 8, 4, 6, 4, 5, 68, 2, 45, 21, 45, 5);
        Set<Integer> removeduplicate = new HashSet<>();
        arr.stream().filter(n -> !removeduplicate.add(n)).forEach(System.out::println);
    }
}
