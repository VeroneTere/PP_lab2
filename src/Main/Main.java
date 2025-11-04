package Main;
import Models.Customer;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static List<Customer> findAllCustomersByName(List<Customer> customers, String name) {
        List<Customer> result = new ArrayList<>();
        for (Customer c : customers) {
            if (c.getFirstName().equalsIgnoreCase(name)) {
                result.add(c);
            }
        }
        return result;
    }

    public static List<Customer> findAllCustomersByCreditCardNumberInRange(List<Customer> customers, long rangeMin, long rangeMax) {
        List<Customer> result = new ArrayList<>();
        for (Customer c : customers) {

            String cardDigits = c.getCardNumber().replaceAll("-", "");
            Long card = Long.parseLong(cardDigits);
            if (card >= rangeMin && card <= rangeMax) {
                result.add(c);
            }
        }
        return result;
    }

    public static List<Customer> findAllCustomersByNegativeBalance(List<Customer> customers) {
        List<Customer> result = new ArrayList<>();
        for (Customer c : customers) {
            if (c.getCardBalance() < 0) {
                result.add(c);
            }
        }
        return result;
    }
    public static void printAllCustomers(List<Customer> customers) {

        System.out.println("Список всіх покупців:");
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    public static void addCustomer(List<Customer> customers, Scanner sc) {

        System.out.print("Введіть ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        for (Customer c : customers) {
            if (c.getId() == id) {
                System.out.println("Помилка: Клієнт з таким ID уже існує.");
                return;
            }
        }
        System.out.print("Введіть ім'я: ");
        String firstName = sc.nextLine().trim();
        System.out.print("Введіть по батькові: ");
        String middleName = sc.nextLine().trim();
        System.out.print("Введіть прізвище: ");
        String lastName = sc.nextLine().trim();
        System.out.print("Введіть адресу: ");
        String address = sc.nextLine().trim();
        System.out.print("Введіть номер картки (у форматі XXXX-XXXX-XXXX-XXXX): ");
        String cardNumber = sc.nextLine().trim();
        System.out.print("Введіть баланс: ");
        float balance = sc.nextFloat();
        sc.nextLine();

        Customer newCustomer = new Customer(id, firstName, middleName, lastName, address, cardNumber, balance);
        customers.add(newCustomer);
        System.out.println("Клієнта успішно додано: " + newCustomer);
    }

    public static void removeCustomerById(List<Customer> customers, int id) {
        boolean found = false;
        for (int i = 0; i < customers.size(); i++) {
            if (customers.get(i).getId() == id) {
                Customer removed = customers.remove(i);
                System.out.println("Клієнта видалено: " + removed);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Клієнта з ID " + id + " не знайдено.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Customer> customers = new ArrayList<>();
        customers.add(new Customer(1, "Олег", "Іванович", "Петренко", "м. Київ, вул. Хрещатик, 10", "1234-5678-9012-3456", -1500.75f));
        customers.add(new Customer(2, "Марія", "Василівна", "Коваль", "м. Львів, вул. Шевченка, 25", "2345-6789-0123-4567", 320.00f));
        customers.add(new Customer(3, "Ігор", "Петрович", "Сидоренко", "м. Одеса, вул. Дерибасівська, 3", "3456-7890-1234-5678", 2789.50f));
        customers.add(new Customer(4, "Катерина", "Миколаївна", "Ткачук", "м. Харків, просп. Науки, 45", "4567-8901-2345-6789", 950.10f));
        customers.add(new Customer(5, "Віктор", "Сергійович", "Бондар", "м. Дніпро, вул. Центральна, 12", "5678-9012-3456-7890", -4120.00f));
        customers.add(new Customer(6, "Оксана", "Олегівна", "Лисенко", "м. Вінниця, вул. Соборна, 99", "6789-0123-4567-8901", -640.30f));
        customers.add(new Customer(7, "Руслан", "Андрійович", "Мельник", "м. Чернігів, вул. Перемоги, 7", "7890-1234-5678-9012", 125.00f));
        customers.add(new Customer(8, "Катерина", "Іванівна", "Поліщук", "м. Полтава, вул. Котляревського, 5", "8901-2345-6789-0123", 500.00f));
        customers.add(new Customer(9, "Олег", "Володимирович", "Савчук", "м. Суми, просп. Шевченка, 15", "9012-3456-7890-1234", -250.50f));
        customers.add(new Customer(10, "Наталія", "Петрівна", "Коваленко", "м. Житомир, вул. Київська, 30", "0123-4567-8901-2345", 8700.99f));
        customers.add(new Customer(11, "Сергій", "Михайлович", "Григоренко", "м. Черкаси, бульв. Шевченка, 8", "1111-2222-3333-4444", -10.00f));
        customers.add(new Customer(12, "Тетяна", "Олексіївна", "Мороз", "м. Рівне, вул. Замкова, 1", "2222-3333-4444-5555", 150.25f));
        customers.add(new Customer(13, "Дмитро", "Сергійович", "Король", "м. Луцьк, просп. Волі, 18", "3333-4444-5555-6666", -980.00f));
        customers.add(new Customer(14, "Олена", "Петрівна", "Кузьменко", "м. Ужгород, пл. Театральна, 5", "4444-5555-6666-7777", 4500.00f));
        customers.add(new Customer(15, "Катерина", "Ігорович", "Левченко", "м. Івано-Франківськ, вул. Незалежності, 100", "5555-6666-7777-8888", 0.00f));
        customers.add(new Customer(16, "Віра", "Миколаївна", "Потапчук", "м. Тернопіль, вул. Руська, 40", "6666-7777-8888-9999", 670.80f));
        customers.add(new Customer(17, "Андрій", "Васильович", "Федишин", "м. Хмельницький, вул. Кам'янецька, 21", "7777-8888-9999-0000", -350.15f));
        customers.add(new Customer(18, "Юлія", "Олегівна", "Кравчук", "м. Чернівці, вул. Головна, 150", "8888-9999-0000-1111", 12000.50f));
        customers.add(new Customer(19, "Богдан", "Анатолійович", "Когут", "м. Кропивницький, вул. Велика Перспективна, 8", "9999-0000-1111-2222", -100.00f));
        customers.add(new Customer(20, "Світлана", "Іванівна", "Герасименко", "м. Миколаїв, просп. Центральний, 60", "0000-1111-2222-3333", 540.60f));
        customers.add(new Customer(21, "Роман", "Петрович", "Марченко", "м. Херсон, вул. Суворова, 55", "1010-2020-3030-4040", 789.00f));
        customers.add(new Customer(22, "Ірина", "Володимирівна", "Захарченко", "м. Запоріжжя, просп. Соборний, 20", "2121-3232-4343-5454", -50.99f));
        customers.add(new Customer(23, "Олександр", "Миколайович", "Волков", "м. Суми, вул. Героїв Сумщини, 10", "3030-4040-5050-6060", 3100.00f));
        customers.add(new Customer(24, "Софія", "Андріївна", "Лис", "м. Чернігів, просп. Миру, 33", "4040-5050-6060-7070", -2200.00f));
        customers.add(new Customer(25, "Петро", "Іванович", "Гнатюк", "м. Вінниця, вул. Пирогова, 17", "5050-6060-7070-8080", 15.75f));

        int action;

        do {
            System.out.println();
            System.out.println("|--------*#*#*#*#*#*#*#*#*--------|");
            System.out.println("1. Вивід всіх покупців за вказаним іменем.");
            System.out.println("2. Вивід всіх покупців з номером картки у заданому діапазоні.");
            System.out.println("3. Вивід всіх покупців з від'ємним балансом.");
            System.out.println("4. Додати нового покупця.");
            System.out.println("5. Видалити покупця за ID.");
            System.out.println("6. Вивести всіх покупців.");
            System.out.println("0. Вихід");
            System.out.println("|--------*#*#*#*#*#*#*#*#*--------|");
            System.out.println();

            System.out.print("Виберіть дію: ");
            try {
                action = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Помилка: Введіть ціле число.");
                sc.nextLine();
                action = -1;
            }

            while (action < 0 || action > 6) {
                System.out.print("Помилка. \nПовторіть спробу: ");
                try {
                    action = sc.nextInt();
                } catch (Exception e) {
                    System.out.println("Помилка: Введіть ціле число.");
                    sc.nextLine();
                }
            }

            switch (action) {
                case 1:
                    sc.nextLine();
                    System.out.print("Введіть ім'я: ");
                    String name = sc.nextLine();
                    List<Customer> foundCustomersByName = findAllCustomersByName(customers, name);
                    if (foundCustomersByName.isEmpty()) {
                        System.out.println("Покупців не знайдено.");
                    } else {
                        System.out.println("Список Покупців з заданим іменем: ");
                        for (Customer c : foundCustomersByName) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 2:
                    try {
                        System.out.print("Введіть початок діапазону: ");
                        long rangeStart = sc.nextLong();
                        System.out.print("Введіть кінець діапазону: ");
                        long rangeEnd = sc.nextLong();

                        List<Customer> foundCustomersByCardRange = findAllCustomersByCreditCardNumberInRange(customers, rangeStart, rangeEnd);
                        if (foundCustomersByCardRange.isEmpty()) {
                            System.out.println("Покупців не знайдено.");
                        } else {
                            System.out.println("Список покупців з номером картки в заданому інтервалі");
                            for (Customer c : foundCustomersByCardRange) {
                                System.out.println(c);
                            }
                        }
                    } catch (Exception e) {
                        System.out.println("Помилка: Введіть коректні числові значення для діапазону.");
                        sc.nextLine();
                    }
                    break;

                case 3:
                    List<Customer> foundCustomersByNegativeBalance = findAllCustomersByNegativeBalance(customers);
                    if (foundCustomersByNegativeBalance.isEmpty()) {
                        System.out.println("Покупців не знайдено.");
                    } else {
                        System.out.println("Кількість покупців з боргом: " + foundCustomersByNegativeBalance.size());
                        System.out.println("Список покупців з боргом: ");
                        for (Customer c : foundCustomersByNegativeBalance) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 4:
                    addCustomer(customers, sc);
                    break;

                case 5:
                    try {
                        System.out.print("Введіть ID клієнта для видалення: ");
                        int idToRemove = sc.nextInt();
                        removeCustomerById(customers, idToRemove);
                    } catch (Exception e) {
                        System.out.println("Помилка: Введіть коректне ціле число для ID.");
                        sc.nextLine();
                    }
                    break;
                case 6:
                    printAllCustomers(customers);
                    break;
            }
        } while (action != 0);

        sc.close();
    }
}