import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("==Chuong trinh quan ly nhan su==");
        System.out.println("1.Show all employee");
        System.out.println("2.Create employee");
        System.out.println("3.Update an employee");
        System.out.println("4.Delete an employee");
        System.out.println("5.Exit");
        System.out.println("Enter function number :");
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        while(n<1 ||n>5){
            System.out.println("Nhập laại n ");
            n=sc.nextInt();
        }
        while (n>=1 && n<=5) {
            if (n == 1) {
                System.out.println("List all employee ");
                System.out.println("Đặng Quang Huy ");
                System.out.println("1.Show all employee");
                System.out.println("2.Create employee");
                System.out.println("3.Update an employee");
                System.out.println("4.Delete an employee");
                System.out.println("5.Exit");
                System.out.println("Enter function number :");
                n = sc.nextInt();
                while (n < 1 || n > 5) {
                    System.out.println("Nhập laại n ");
                    n = sc.nextInt();
                }
            } else if (n == 2) {
                System.out.println("Crete employee ");
                System.out.println("Đặng Quang Huy ");
                System.out.println("1.Show all employee");
                System.out.println("2.Create employee");
                System.out.println("3.Update an employee");
                System.out.println("4.Delete an employee");
                System.out.println("5.Exit");
                System.out.println("Enter function number :");
                n = sc.nextInt();
                while (n < 1 || n > 5) {
                    System.out.println("Nhập laại n ");
                    n = sc.nextInt();
                }
            } else if (n == 3) {
                System.out.println("Update employee ");
                System.out.println("Đặng Quang Huy ");
                System.out.println("1.Show all employee");
                System.out.println("2.Create employee");
                System.out.println("3.Update an employee");
                System.out.println("4.Delete an employee");
                System.out.println("5.Exit");
                System.out.println("Enter function number :");
                n = sc.nextInt();
                while (n < 1 || n > 5) {
                    System.out.println("Nhập laại n ");
                    n = sc.nextInt();
                }
            } else if (n == 4) {
                System.out.println("Delete employee ");
                System.out.println("Đặng Quang Huy ");
                System.out.println("1.Show all employee");
                System.out.println("2.Create employee");
                System.out.println("3.Update an employee");
                System.out.println("4.Delete an employee");
                System.out.println("5.Exit");
                System.out.println("Enter function number :");
                n = sc.nextInt();
                while (n < 1 || n > 5) {
                    System.out.println("Nhập laại n ");
                    n = sc.nextInt();
                }
            } else if (n == 5) {
                System.out.println("Exit");
                System.out.println("1.Show all employee");
                System.out.println("2.Create employee");
                System.out.println("3.Update an employee");
                System.out.println("4.Delete an employee");
                System.out.println("5.Exit");
                System.out.println("Enter function number :");
                n = sc.nextInt();
                while (n < 1 || n > 5) {
                    System.out.println("Nhập laại n ");
                    n = sc.nextInt();
                }
            }
        }
    }
}