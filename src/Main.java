import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Nhập vào kich thước mảng: ");
        int n=scan.nextInt();
        int array[]=new int[n];
        System.out.println("Nhập vào phần tử mảng:");
        for(int i=0;i<n;i++){
             array[i]=scan.nextInt();
        }
        System.out.print("Mảng trước khi sắp xếp theo thứ tự đảo ngược: [");
        for(int i=0;i<n;i++){
            System.out.print(array[i]);
            if(i!=n-1){
                System.out.print(", ");
            }}System.out.println("]");
        for(int i=0;i<n/2;i++){
            int temp =array[i];
                array[i]=array[n-i-1];
                array[n-i-1]=temp;

        }
        System.out.print("Mảng sau khi sắp xếp theo thứ tự đảo ngược: [");
        for(int i=0;i<n;i++){
            System.out.print(array[i]);
            if(i!=n-1){
                System.out.print(", ");
            }

        }System.out.print("]");
    }
}