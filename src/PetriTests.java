public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else           { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        // normal
        Microbe m = new Microbe("Bob", "E.coli", 60, 1.0);
        check("constructor keeps good values", m.getEnergy() == 60 && m.getSize() == 1.0 && m.getGeneration() == 1);

        m.eat(10);
        check("eat adds food", m.getEnergy() == 70);

        Microbe bob = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe d = bob.divide();
        check("divide: Bob 45, Bob-g2 45 gen 2",
                bob.getEnergy() == 45 && d.getEnergy() == 45 && d.getName().equals("Bob-g2") && d.getGeneration() == 2);

        // boundary
        Microbe full = new Microbe("f", "s", 95, 1.0);
        full.eat(20);
        check("energy is capped at 100", full.getEnergy() == 100);

        Microbe zero = new Microbe("z", "s", 0, 1.0);
        check("energy 0 is alive before live()", zero.isAlive());
        zero.live();
        check("energy 0 after live() is dead", !zero.isAlive() && zero.getEnergy() == 0);

        check("energy 80 can divide", new Microbe("a", "s", 80, 1.0).canDivide());
        check("energy 79 cannot divide", !new Microbe("a", "s", 79, 1.0).canDivide());

        // invalid
        Microbe bad = new Microbe("", " ", 500, -3);
        check("bad constructor values replaced",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                && bad.getEnergy() == 50 && bad.getSize() == 1.0);

        check("setSize NaN rejected", !m.setSize(Double.NaN) && m.getSize() == 1.0);
        check("setName blank rejected", !m.setName("   ") && m.getName().equals("Bob"));
        check("eat negative rejected", !m.eat(-5) && m.getEnergy() == 70);

        PetriDish badDish = new PetriDish(null, 0);
        check("bad dish gets dish and 10", badDish.getLabel().equals("dish") && badDish.getCapacity() == 10);

        // dish
        PetriDish dish = new PetriDish("A", 5);
        Microbe a = new Microbe("a", "s", 1, 1.0);
        Microbe b = new Microbe("b", "s", 50, 1.0);
        dish.add(a);
        dish.add(b);
        a.live();
        check("removeDead removes 1 and shifts", dish.removeDead() == 1 && dish.get(0) == b && dish.getCount() == 1);

        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
