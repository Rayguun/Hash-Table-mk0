public class Main {
    public static void main(String[] args) {
        MyHashTable<String, Integer> table = new MyHashTable<>(5);

        // Add
        System.out.println("Adding elements...");
        table.put("A", 1);
        table.put("B", 2);
        table.put("C", 3);
        table.put("D", 4);
        table.put("E", 5); // triggers resize
        table.print();

        // Get
        System.out.println("\nGet B: " + table.get("B"));
        System.out.println("Get E: " + table.get("E"));

        // Update
        System.out.println("\nUpdating B to 20...");
        table.put("B", 20);
        table.print();

        // Remove
        System.out.println("\nRemoving C...");
        table.remove("C");
        table.print();

        // Search
        System.out.println("\nContains A? " + table.containsKey("A"));
        System.out.println("Contains C? " + table.containsKey("C"));

        // Add more to show resize
        System.out.println("\nAdding F, G, H...");
        table.put("F", 6);
        table.put("G", 7);
        table.put("H", 8);
        table.print();
    }
}