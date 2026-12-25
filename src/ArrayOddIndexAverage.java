import java.util.Scanner;

class BaseMatrix {
    protected int[] c;

    public BaseMatrix(int[] inputData) {
        this.c = inputData;
    }
}

public class ArrayOddIndexAverage extends BaseMatrix {

    public ArrayOddIndexAverage(int[] inputData) {
        super(inputData);
    }

    public double calculateOddIndexAverage() {
        double sum = 0;
        int count = 0;

        for (int i = 1; i < c.length; i += 2) {
            sum += c[i];
            count++;
        }

        if (count == 0) return 0.0;

        return sum / count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] data = new int[17];

        System.out.println("შემოიტანეთ 17 მთელი რიცხვი:");
        for (int i = 0; i < 17; i++) {
            System.out.print("c[" + i + "]: ");
            data[i] = sc.nextInt();
        }

        ArrayOddIndexAverage myObj = new ArrayOddIndexAverage(data);
        double avg = myObj.calculateOddIndexAverage();

        System.out.println("\nკენტინდექსიანი ელემენტების საშუალო არითმეტიკულია: " + avg);
    }
}