package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void MyArrayList(){
        List<String> items = new ArrayList<String>();
        items.add("Яблука");
        items.add("Вишні");
        items.add("Черешні");
        System.out.println("Список фруктів: ");
        for (var item : items)
            System.out.println(item);

        System.out.println("item 0: " + items.get(0));

        items.set(1, "Манго");
        System.out.println("Зміна елемента 1: ");
        for (var item : items)
            System.out.println(item);

        System.out.println("Видалення по індексу");
        items.remove(0);
        for (var item : items)
            System.out.println(item);

        System.out.println("Видалення по нпзві");
        items.remove("Манго");
        for (var item : items)
            System.out.println(item);
    }

    public static void SortArrayList(){
        List<Integer> numbers = new ArrayList<>(Arrays.asList(2,7,3,23,65,21));
        Collections.sort(numbers);
        System.out.println("Відсортований список " + numbers);
        numbers.sort(null);
        System.out.println("Відсортований список " + numbers);
        Collections.sort(numbers,Collections.reverseOrder());
        System.out.println("Відсортований список " + numbers);


        System.out.println("Мінімальне число: " + Collections.min(numbers));
        System.out.println("Максимальне число: " + Collections.max(numbers));
    }

    public static void ArrayRemoveItem(){
        List<String> colors = new ArrayList<>(Arrays.asList("Зелений","Синій","Червоний","Фіолетовий"));
        Iterator<String> iter = colors.iterator();
        while (iter.hasNext()){
            if (iter.next().equals("Синій"))
                iter.remove();
        }
        System.out.println("Список кольорів: " + colors);

        colors = new ArrayList<>(Arrays.asList("Зелений", "Жовтий","Синій","Червоний","Фіолетовий","Жовтий"));
        colors.removeAll(Arrays.asList("Жовтий"));
        System.out.println("Список кольорів: " + colors);

        colors = new ArrayList<>(Arrays.asList("Зелений", "Жовтий","Блакитний","Червоний"));
        colors = colors.stream()
                .filter(c->!c.equals("Блакитний"))
                .collect(Collectors.toList());
        System.out.println("Remove steam " + colors);

    }

    //Dictionary - c#
    public static void MyHashMap(){
        Map<String, Integer> map = new HashMap<>();
        map.put("Іван", 24);
        map.put("Мирон", 64);
        map.put("Семен", 18);
        map.put("Мальвіна", 8);
        System.out.println("HashMap " + map);
        System.out.println("Вік Мирона: " + map.get("Мирон"));

        for (var key : map.keySet()){
            System.out.println();
        }
    }

    public static void ListMenu() {
            Scanner scanner = new Scanner(System.in);
            ArrayList<Integer> list = new ArrayList<>();

            System.out.println("Введіть числа (через пробіл), а потім натисніть Enter:");
            String[] input = scanner.nextLine().split(" ");
            for (String s : input) {
                try {
                    list.add(Integer.parseInt(s));
                } catch (NumberFormatException e) {
                    System.out.println("Пропущено некоректне значення: " + s);
                }
            }

            while (true) {
                System.out.println("\nМеню:");
                System.out.println("1 - Додати елемент в список");
                System.out.println("2 - Видалити елемент з списку");
                System.out.println("3 - Показати вміст списку");
                System.out.println("4 - Перевірити чи є значення в списку");
                System.out.println("5 - Замінити значення в списку");
                System.out.println("0 - Вихід");

                System.out.print("Ваш вибір: ");
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Введіть число для додавання: ");
                        int num = scanner.nextInt();
                        list.add(num);
                        System.out.println("Новий бобер на базі");
                    }
                    case 2 -> {
                        System.out.print("Введіть число для видалення: ");
                        int num = scanner.nextInt();
                        if (list.remove((Integer) num)) {
                            System.out.println("Число покинуло чат");
                        } else {
                            System.out.println("Такого числа немає у списку");
                        }
                    }
                    case 3 -> {
                        System.out.println("Вміст списку: " + list);
                    }
                    case 4 -> {
                        System.out.print("Введіть число для перевірки: ");
                        int num = scanner.nextInt();
                        if (list.contains(num)) {
                            System.out.println("Число є в списку");
                        } else {
                            System.out.println("Числа немає в списку");
                        }
                    }
                    case 5 -> {
                        System.out.print("Введіть індекс елемента для заміни: ");
                        int index = scanner.nextInt();
                        if (index >= 0 && index < list.size()) {
                            System.out.print("Введіть нове значення: ");
                            int newValue = scanner.nextInt();
                            list.set(index, newValue);
                            System.out.println("Значення замінено");
                        } else {
                            System.out.println("Некоректний індекс");
                        }
                    }
                    case 0 -> {
                        System.out.println("Вихід з програми");
                        return;
                    }
                    default -> System.out.println("Введіть існуючий варіант");
                }
        }
    }


    public static void UserManager() {
            Scanner scanner = new Scanner(System.in);
            HashMap<String, String> users = new HashMap<>();

            while (true) {
                System.out.println("\nМеню:");
                System.out.println("1 - Додати нового користувача");
                System.out.println("2 - Видалити існуючого користувача");
                System.out.println("3 - Перевірити чи існує користувач");
                System.out.println("4 - Змінити логін існуючого користувача");
                System.out.println("5 - Змінити пароль існуючого користувача");
                System.out.println("0 - Вихід");
                System.out.print("Ваш вибір: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Введіть логін: ");
                        String login = scanner.nextLine();
                        System.out.print("Введіть пароль: ");
                        String password = scanner.nextLine();
                        if (users.containsKey(login)) {
                            System.out.println("Бобер із таким логіном вже існує");
                        } else {
                            users.put(login, password);
                            System.out.println("Бобер додався");
                        }
                    }
                    case 2 -> {
                        System.out.print("Введіть логін для видалення: ");
                        String login = scanner.nextLine();
                        if (users.remove(login) != null) {
                            System.out.println("Бобра видалено");
                        } else {
                            System.out.println("Бобра з таким логіном не знайдено");
                        }
                    }
                    case 3 -> {
                        System.out.print("Введіть логін для перевірки: ");
                        String login = scanner.nextLine();
                        if (users.containsKey(login)) {
                            System.out.println("Бобер існує");
                        } else {
                            System.out.println("Бобра не знайдено");
                        }
                    }
                    case 4 -> {
                        System.out.print("Введіть старий логін: ");
                        String oldLogin = scanner.nextLine();
                        if (users.containsKey(oldLogin)) {
                            System.out.print("Введіть новий логін: ");
                            String newLogin = scanner.nextLine();
                            String password = users.remove(oldLogin);
                            users.put(newLogin, password);
                            System.out.println("Логін змінено");
                        } else {
                            System.out.println("Бобра не знайдено");
                        }
                    }
                    case 5 -> {
                        System.out.print("Введіть логін: ");
                        String login = scanner.nextLine();
                        if (users.containsKey(login)) {
                            System.out.print("Введіть новий пароль: ");
                            String newPassword = scanner.nextLine();
                            users.put(login, newPassword);
                            System.out.println("Пароль змінено");
                        } else {
                            System.out.println("Бобра не знайдено");
                        }
                    }
                    case 0 -> {
                        System.out.println("Вихід з програми");
                        return;
                    }
                    default -> System.out.println("Введіть існуючий варіант");
                }
            }
    }

    public static void ServerQueueApp() {
            Scanner scanner = new Scanner(System.in);
            PriorityQueue<ClientRequest> requestQueue = new PriorityQueue<>();
            LinkedList<ClientRequest> logQueue = new LinkedList<>();

            while (true) {
                System.out.println("\nМеню:");
                System.out.println("1 - Додати новий запит");
                System.out.println("2 - Обробити наступний запит");
                System.out.println("3 - Показати чергу запитів");
                System.out.println("4 - Показати статистику оброблених запитів");
                System.out.println("0 - Вихід");
                System.out.print("Ваш вибір: ");

                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Введіть імя клієнта: ");
                        String name = scanner.nextLine();
                        System.out.print("Введіть пріоритет: ");
                        int priority = scanner.nextInt();
                        ClientRequest request = new ClientRequest(name, priority);
                        requestQueue.add(request);
                        System.out.println("Запит додався");
                    }
                    case 2 -> {
                        if (!requestQueue.isEmpty()) {
                            ClientRequest next = requestQueue.poll();
                            System.out.println("Обробляється: " + next);
                            logQueue.add(next);
                        } else {
                            System.out.println("Черга порожня");
                        }
                    }
                    case 3 -> {
                        if (requestQueue.isEmpty()) {
                            System.out.println("Черга порожня");
                        } else {
                            System.out.println("Черга запитів:");
                            for (ClientRequest r : requestQueue) {
                                System.out.println(r);
                            }
                        }
                    }
                    case 4 -> {
                        if (logQueue.isEmpty()) {
                            System.out.println("Статистика порожня");
                        } else {
                            System.out.println("Оброблені запити:");
                            for (ClientRequest r : logQueue) {
                                System.out.println(r);
                            }
                        }
                    }
                    case 0 -> {
                        System.out.println("Вихід з програми");
                        return;
                    }
                    default -> System.out.println("Введіть існуючий варіант");
                }
            }
    }

    public static void main(String[] args) {
        System.out.println("Робота з колекціями");
//        MyArrayList();
//        SortArrayList();
//        ArrayRemoveItem();
//        MyHashMap();

//        List<Person> people = Arrays.asList(
//                new Person("Семен", 35),
//                new Person("Андрій", 28),
//                new Person("Марко", 14)
//        );
//        Collections.sort(people);
//        System.out.println("Відсортований список " + people);
//        Collections.sort(people, Comparator.comparing(Person::getName));
//        System.out.println("По імені: " + people);

//    ListMenu();
//    UserManager();
      ServerQueueApp();

    }
}