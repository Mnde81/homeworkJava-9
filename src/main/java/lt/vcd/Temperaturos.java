
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Temperaturos {
    public static void main(String[] args) {

        List<Double> temperaturos = new ArrayList<>();

        try {

            Scanner scanner = new Scanner(new File("temperaturos.txt"));

            int n = scanner.nextInt();

            for (int i = 0; i < n; i++) {
                temperaturos.add(scanner.nextDouble());
            }

            scanner.close();

            double min = temperaturos.get(0);
            double max = temperaturos.get(0);
            double suma = 0;

            for (double temperatura : temperaturos) {

                if (temperatura < min) {
                    min = temperatura;
                }

                if (temperatura > max) {
                    max = temperatura;
                }

                suma += temperatura;
            }

            double vidurkis = suma / temperaturos.size();

            System.out.println("Maziausia temperatura: " + min);

            System.out.println("Didziausia temperatura: " + max);

            System.out.println("Vidutine temperatura: " + vidurkis);


        } catch (FileNotFoundException e) {
            System.out.println("Failas nerastas");
        }
    }
}
