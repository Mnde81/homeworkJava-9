package lt.vcd;


public class OMasyvas<T> {

    // Generic array attribute
    private T[] array;

    // Constructor
    @SuppressWarnings("unchecked")
    public OMasyvas(int size) {
        array = (T[]) new Object[size];
    }

    // Sets a value at the specified index
    public void set(int index, T value) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Index is outside the array bounds");
        }

        array[index] = value;
    }

    // Returns a value at the specified index
    public T get(int index) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Index is outside the array bounds");
        }

        return array[index];
    }

    // Returns all array elements as a formatted string
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");

        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                result.append(", ");
            }

            result.append(i).append("=>\"")
                    .append(array[i]).append("\"");
        }

        result.append("]");
        return result.toString();
    }

    // Main method for testing
    public static void main(String[] args) {
        try {
            OMasyvas<String> masyvas = new OMasyvas<>(3);

            masyvas.set(0, "value1");
            masyvas.set(1, "value2");
            masyvas.set(2, "value3");

            System.out.println(masyvas);

            System.out.println("Element at index 1: " + masyvas.get(1));

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
