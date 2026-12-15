public class Main {
    public static void main(String[] args) {
        Microbe bad = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + bad);

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Dmitry", "E.coli", 70, 1.0));
        dish.add(new Microbe("Bob", "E.coli", 90, 1.5));
        dish.add(new Microbe("Tiny", "E.coli", 40, 0.5));
        dish.add(new Microbe("Giant", "S.aureus", 60, 4.0));
        dish.add(new Microbe("Spot", "S.aureus"));

        dish.printReport();

        for (int t = 1; t <= 10; t++) {
            if (t <= 4) {
                dish.feedAll(20);
            }
            int born = dish.tick();
            System.out.println("Daughters added: " + born);
            dish.printReport();
            int removed = dish.removeDead();
            System.out.println("Removed dead: " + removed);
            System.out.println();
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.println("Average energy: " + String.format("%.1f", dish.averageEnergy()));
    }
}
