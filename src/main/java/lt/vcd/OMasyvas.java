package lt.vcd;


public class OMasyvas<T> {

    private T[] array;

    public OMasyvas(int size) {
        array = (T[]) new Object[size];
    }

    public void set(int index, T value) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Indeksas yra uz masyvo ribu");
        }

        array[index] = value;
    }

    public T get(int index) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Indeksas yra uz masyvo ribu");
        }

        return array[index];
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");

        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                result.append(", ");
            }

            result.append(i).append("=>\"").append(array[i]).append("\"");
        }

        result.append("]");
        return result.toString();
    }


    public static void main(String[] args) {
        try {
            OMasyvas<String> masyvas = new OMasyvas<>(3);
            masyvas.set(0, "value1");
            masyvas.set(1, "value2");
            masyvas.set(2, "value3");

            System.out.println(masyvas);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
