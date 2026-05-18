import java.util.*;

public class Lab5_Variant5 {

    static class Department {
        private String name;
        private List<Position> positions;

        public Department(String name) {
            this.name = name;
            this.positions = new ArrayList<>();
        }

        public void addPosition(Position p) {
            positions.add(p);
            System.out.println("[Відділ] Додано посаду: " + p.getName());
        }

        public String getName() { return name; }
        public List<Position> getPositions() { return positions; }

        class Position {
            private String title;
            private List<String> employees;

            public Position(String title) {
                this.title = title;
                this.employees = new ArrayList<>();
                System.out.println("[Посада] Створено посаду \"" + title
                        + "\" у відділі \"" + Department.this.name + "\"");
            }

            public void addEmployee(String fullName) {
                employees.add(fullName);
                System.out.println("[Посада] До посади \"" + title
                        + "\" додано співробітника: " + fullName);
            }

            public String getName() { return title; }
            public List<String> getEmployees() { return employees; }

            @Override
            public String toString() {
                return String.format("  Посада: %-25s | Співробітники: %s",
                        title, employees.isEmpty() ? "(немає)" : String.join(", ", employees));
            }
        }

        public Position findPositionByTitle(String title) {
            System.out.println("\n[Пошук] Шукаємо посаду \"" + title + "\" у відділі \"" + this.name + "\"...");
            for (Position p : positions) {
                if (p.getName().equalsIgnoreCase(title)) {
                    System.out.println("[Пошук] Знайдено!");
                    return p;
                }
            }
            System.out.println("[Пошук] Не знайдено.");
            return null;
        }

        public List<Position> findPositionsByEmployee(String fullName) {
            System.out.println("\n[Пошук] Шукаємо всі посади співробітника \"" + fullName + "\"...");
            List<Position> result = new ArrayList<>();
            for (Position p : positions) {
                for (String e : p.getEmployees()) {
                    if (e.equalsIgnoreCase(fullName)) {
                        result.add(p);
                        break;
                    }
                }
            }
            if (result.isEmpty()) {
                System.out.println("[Пошук] Жодної посади не знайдено.");
            } else {
                System.out.println("[Пошук] Знайдено посад: " + result.size());
            }
            return result;
        }

        public void print() {
            System.out.println("\n╔══════════════════════════════════════════════════╗");
            System.out.println("║  Відділ: " + name);
            System.out.println("╠══════════════════════════════════════════════════╣");
            if (positions.isEmpty()) {
                System.out.println("║  (посад немає)");
            } else {
                for (Position p : positions) {
                    System.out.println("║" + p);
                }
            }
            System.out.println("╚══════════════════════════════════════════════════╝");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть назву відділу: ");
        String deptName = scanner.nextLine();
        Department department = new Department(deptName);

        System.out.print("Скільки посад додати? ");
        int positionCount = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 0; i < positionCount; i++) {
            System.out.print("\nНазва посади #" + (i + 1) + ": ");
            String posTitle = scanner.nextLine();
            Department.Position position = department.new Position(posTitle);

            System.out.print("Кількість співробітників для цієї посади: ");
            int empCount = Integer.parseInt(scanner.nextLine().trim());
            for (int j = 0; j < empCount; j++) {
                System.out.print("  ПІБ співробітника #" + (j + 1) + ": ");
                position.addEmployee(scanner.nextLine());
            }
            department.addPosition(position);
        }

        department.print();

        System.out.print("\nВведіть назву посади для пошуку: ");
        String searchTitle = scanner.nextLine();
        Department.Position found = department.findPositionByTitle(searchTitle);
        if (found != null) {
            System.out.println("Результат: " + found);
        }

        System.out.print("\nВведіть ПІБ співробітника для пошуку його посад: ");
        String searchEmp = scanner.nextLine();
        List<Department.Position> empPositions = department.findPositionsByEmployee(searchEmp);
        if (!empPositions.isEmpty()) {
            System.out.println("Посади співробітника \"" + searchEmp + "\":");
            empPositions.forEach(System.out::println);
        }

        scanner.close();
        System.out.println("\n[Програму завершено]");
    }
}