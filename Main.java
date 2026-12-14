public class Main {
    public static void main(String[] args) {
        Garage garage = new Garage();

        Car car1 = new Car("A001AA", "Toyota Camry", 2020, 45000, true);
        Car car2 = new Car("A002AA", "BMW X5", 2022, 20000, true);
        Car car3 = new Car("A003AA", "Toyota Camry", 2018, 80000, false);
        Car car4 = new Car("A004AA", "Mercedes E", 2023, 15000, true);
        Car car5 = new Car("A005AA", "BMW X5", 2021, 30000, false);
        Car car6 = new Car("A006AA", "Audi A6", 2024, 10000, true);

        // Добавление автомобилей
        garage.add(car1);
        garage.add(car2);
        garage.add(car3);
        garage.add(car4);
        garage.add(car5);
        garage.add(car6);

        // Получение всех автомобилей
        System.out.println("Все автомобили:");
        garage.getAll().forEach(System.out::println);

        // Поиск по госномеру
        System.out.println("\nПоиск A001AA:");
        System.out.println(garage.findByPlate("A001AA"));

        // Поиск отсутствующего автомобиля
        System.out.println("\nПоиск отсутствующего номера:");
        System.out.println(garage.findByPlate("UNKNOWN"));

        // Удаление автомобиля
        System.out.println("\nУдаление A005AA:");
        System.out.println(garage.remove("A005AA"));

        // Повторное удаление для проверки false
        System.out.println("Повторное удаление A005AA:");
        System.out.println(garage.remove("A005AA"));

        // Защитная копия списка
        System.out.println("\nКоличество автомобилей до изменения копии:");
        System.out.println(garage.getAll().size());
        garage.getAll().clear();
        System.out.println("Количество автомобилей после очистки копии:");
        System.out.println(garage.getAll().size());

        // Stream API: свободные автомобили новее 2020 года
        System.out.println("\nСвободные автомобили новее 2020 года:");
        System.out.println(garage.availablePlatesNewerThan(2020));

        // Группировка по модели
        System.out.println("\nГруппировка по моделям:");
        garage.groupByModel().forEach((model, list) -> {
            System.out.println(model + ":");
            list.forEach(System.out::println);
        });

        // Ошибка: некорректные данные конструктора
        System.out.println("\nПроверка некорректных данных:");
        try {
            new Car("BAD001", "Toyota", 1980, 10000, true);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка создания автомобиля: " + e.getMessage());
        }

        // Ошибка: добавление дубликата
        System.out.println("\nПроверка дубликата:");
        try {
            Car duplicate = new Car("A001AA", "Honda", 2022, 5000, true);
            garage.add(duplicate);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления: " + e.getMessage());
        }
    }
}
