public class Main {
    public static void main(String[] args) {
        Cache<String> cache = new Cache<>(3);

        cache.add("A");
        cache.add("B");
        cache.add("C");
        System.out.println("После добавления: " + cache);

        cache.add("D"); 
        System.out.println("После добавления D: " + cache);

        System.out.println("Первый: " + cache.getFirst());
        System.out.println("Последний: " + cache.getLast());
        System.out.println("Элемент с индексом 1: " + cache.getItemByIndex(1));

        cache.remove("C");
        System.out.println("После удаления C: " + cache);

        System.out.println("Существует ли B? " + cache.exists("B"));
        System.out.println("Существует ли A? " + cache.exists("A"));
    }
}
