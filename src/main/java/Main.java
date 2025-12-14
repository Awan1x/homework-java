public class Main {

    public static void main(String[] args) {

        Cache<Integer> cache = new Cache<>(3);

        cache.add(1);
        cache.add(2);
        cache.add(3);

        System.out.println("First: " + cache.getFirst()); // 1
        System.out.println("Last: " + cache.getLast());   // 3

        cache.add(4); // 1 должен удалиться

        System.out.println("After adding 4:");
        System.out.println("First: " + cache.getFirst()); // 2
        System.out.println("Last: " + cache.getLast());   // 4

        System.out.println("Exists 3: " + cache.exists(3)); // true
        System.out.println("Exists 1: " + cache.exists(1)); // false

        cache.remove(3);
        System.out.println("After removing 3:");
        System.out.println("Exists 3: " + cache.exists(3)); // false

        System.out.println("Item at index 0: " + cache.getItemByIndex(0));
        System.out.println("Item at index 10: " + cache.getItemByIndex(10)); // null
    }
}
