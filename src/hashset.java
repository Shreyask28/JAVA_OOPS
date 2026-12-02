import java.util.HashSet;

public class hashset {

public static void main(String[] args) {
    HashSet<Integer> numbers = new HashSet<>();

    // add()
    numbers.add(10);
    numbers.add(20);
    numbers.add(30);
    numbers.add(10);

    // contains()
    System.out.println(numbers.contains(20));

    // remove()
    numbers.remove(30);

    // size()
    System.out.println(numbers.size());

    // isEmpty()
    System.out.println(numbers.isEmpty());

    // Display
    System.out.println(numbers);

}
}
