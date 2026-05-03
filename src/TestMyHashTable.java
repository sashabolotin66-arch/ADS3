import java.util.Random;

public class TestMyHashTable {
    public static void main(String[] args) {
        MyHashTable<MyTestingClass, Integer> table = new MyHashTable<>();
        Random random = new Random();
        int numElements = 10000;
        int test_id = 12345;

        for (int i = 0; i < numElements; i++) {
            MyTestingClass key = new MyTestingClass(random.nextInt(100000));
            table.put(key, i);
        }

        System.out.println("elements added: " + table.getSize());
        table.printBucketSizes();

        MyTestingClass testKey = new MyTestingClass(test_id);
        table.put(testKey, 999);
        System.out.println("Get testKey: " + table.get(testKey));
        System.out.println("Contains 999: " + table.contains(999));
        System.out.println("Key of 999: " + table.getKey(999));
        table.remove(testKey);
        System.out.println("After remove: " + table.get(testKey));
    }
}

class MyTestingClass {
    private int id;

    public MyTestingClass(int id) { this.id = id; }

    @Override
    public int hashCode() {
        return id * 31 + 17;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return id == ((MyTestingClass) o).id;
    }

    @Override
    public String toString() {
        return "id={" + id + "}";
    }
}
