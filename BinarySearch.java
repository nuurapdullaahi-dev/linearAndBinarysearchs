import java.util.Scanner;

public class BinarySearch {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);


        int[] ports = {
                21, 22, 25, 53, 80, 110, 143, 443, 3306
        };


        System.out.print("Enter port number: ");
        int searchPort = input.nextInt();


        int low = 0;
        int high = ports.length - 1;
        int position = -1;

        while (low <= high) {

            int mid = (low + high) / 2;

            if (ports[mid] == searchPort) {
                position = mid + 1;
                break;
            }

            else if (searchPort > ports[mid]) {
                low = mid + 1;
            }

            else {
                high = mid - 1;
            }
        }


        if (position != -1) {
            System.out.println("Port found!");
            System.out.println("Port Number: " + searchPort);
            System.out.println("Position: " + position);
        } else {
            System.out.println("Port not found");
        }

        input.close();
    }
}