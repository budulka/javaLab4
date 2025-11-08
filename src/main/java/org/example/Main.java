package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyArrayList<Integer> list = new MyArrayList<>(10);
        list.add(1);
        list.add(2);
        list.add(3);
        list.addAll( new Integer[]{4, 5, 6});
        list.add(2, 1);
        list.print();
        System.out.println("Removed " + list.remove(2));
        System.out.println("\n");
        list.print();
        list.addAll(4, new Integer[]{10, 10, 11});
        System.out.println("\n");
        list.print();
        list.set(7, 12);
        System.out.println("\n");
        list.print();
        System.out.println("\n");
        System.out.println("Index of 4: " + list.indexOf(4));
        System.out.println("Size of list: " + list.size());
        MyLinkedHashSet<Integer> set = new MyLinkedHashSet<>(10);

        System.out.println(">>> Додаємо елементи 1, 2, 3");
        set.add(1);
        set.add(2);
        set.add(3);
        printSet(set);

        System.out.println(">>> Перевіряємо contains:");
        System.out.println("set.contains(2) = " + set.contains(2));
        System.out.println("set.contains(5) = " + set.contains(5));

        System.out.println(">>> Додаємо дубль 2");
        set.add(2);
        printSet(set);

        System.out.println(">>> Видаляємо 2");
        set.remove(2);
        printSet(set);

        System.out.println(">>> Додаємо 4");
        set.add(4);
        printSet(set);

        System.out.println(">>> Ітерація через for-each:");
        for (Object o : set) {
            System.out.print(o + " ");
        }
        System.out.println();

        MyCache<Integer, String> cache = new MyCache<>(10);
        cache.put(1, "One");
        cache.put(2, "Two");
        cache.put(3, "Three");
        System.out.println("Requesting 1 from cache...: " + cache.get(1) + "\n");
        System.out.println("Requesting 2 from cache...: " + cache.get(2) + "\n");
        cache.remove(1);
        System.out.println("Requesting 1 from cache...: " + cache.get(1));

        for (int i = 0; i < 11; i++) {
            cache.put(i, "" + i);
        }

        System.out.println("Requesting 30 from cache...: " + cache.get(1));

    }
    private static void printSet(MyLinkedHashSet<?> set) {
        for (Object o : set) {
            System.out.print(o + " ");
        }
        System.out.println();
    }

}