public class House {
    // 3 атрибути
    String address;
    int floors;
    boolean hasGarage;

    // Метод 1: Виводить загальну інформацію про будинок
    public void showDetails() {
        System.out.println("Address: " + address + ", Floors: " + floors);
    }

    // Метод 2: Перевіряє наявність гаража
    public void checkGarage() {
        if (hasGarage) {
            System.out.println("Цей дім має гараж. Ти можеш паркувати свою машину");
        } else {
            System.out.println("Немає гаражу. Ти можеш паркувати машину лише на вулиці");
        }
    }
}
