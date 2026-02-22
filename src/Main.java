import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.*;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) throws ExecutionException, InterruptedException {

//        System.out.println(task21());

//        System.out.println(task22());

        task23();

//        System.out.println(task24());

//        task25();
    }

    static List<Integer> task21() {
        List<Integer> nums = List.of(3, 10, 15, 20, 7, 8);
        return nums.stream().filter(n -> n % 2 != 0).map(n -> n * 3).sorted((a, b) ->
                b - a
        ).toList();
    }

    static Map<Character, Long> task22() {
        List<String> names = List.of("Ali", "Aysel", "Murad", "Nigar", "Amin");

        HashMap<Character, Long> characterLongHashMap = new HashMap<>();

        return names.stream().collect(Collectors.groupingBy((name) -> name.charAt(0), Collectors.counting()));

    }

    static void task23() throws ExecutionException, InterruptedException {

        ExecutorService executor = Executors.newFixedThreadPool(3);


        Callable<Integer> task = () -> {
            int result = 0;
            for (int i = 1; i <= 5; i++) {
                result = i * i;
                System.out.println(Thread.currentThread().getName() + ": " + i);
                return result;
            }
            return result;
        };


        Future<Integer> result = executor.submit(task);
        System.out.println(result.get());

        executor.shutdown();
    }

    static List<Integer> task24() {
        List<Integer> nums = List.of(1, 2, 3, 4, 5);
        return nums.stream().filter(n -> n % 2 == 0).map(n -> n * 2).toList();
    }

    static void task25() throws ExecutionException, InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(6);
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6);

        Callable<Integer> task = () -> {
            return numbers.stream().map(n -> {
                int factorial = 1;
                for (int i = 1; i <= n; i++) {
                    factorial *= i;
                }
                System.out.println(Thread.currentThread().getName() + ": " + factorial);
                return factorial;
            }).mapToInt(Integer::intValue).sum();
        };

        Future<Integer> result = executor.submit(task);

        System.out.println(result.get());
        executor.shutdown();
    }
}
