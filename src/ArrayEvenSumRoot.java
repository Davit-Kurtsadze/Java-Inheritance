import java.util.Scanner;

// მშობელი კლასი მასივის შესანახად
class BaseArray {
    protected int[] b;

    public BaseArray(int[] inputData) {
        this.b = inputData;
    }
}

// შვილობილი კლასი ლოგიკის გამოსათვლელად
public class ArrayEvenSumRoot extends BaseArray {

    public ArrayEvenSumRoot(int[] inputData) {
        super(inputData); // მშობელი კლასის კონსტრუქტორის გამოძახება
    }

    public double calculateRootOfEvenSum() {
        long sum = 0;
        for (int value : b) {
            if (value % 2 == 0) {
                sum += value;
            }
        }

        if (sum <= 0) {
            return 0.0;
        }

        return Math.sqrt(sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] data = new int[15];

        System.out.println("შემოიტანეთ 15 მთელი რიცხვი:");
        for (int i = 0; i < 15; i++) {
            System.out.print("b[" + i + "]: ");
            data[i] = sc.nextInt();
        }

        ArrayEvenSumRoot myObj = new ArrayEvenSumRoot(data);
        double result = myObj.calculateRootOfEvenSum();

        System.out.println("\nმასივის ლუწი ელემენტების ჯამიდან კვადრატული ფესვია: " + result);
    }
}