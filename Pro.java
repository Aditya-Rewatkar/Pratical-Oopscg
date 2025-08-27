import java.util.Scanner;

public class Pro {
    int n;
    String[] name;
    int[] price;

    public Pro() 
    {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter the number of products you bought: ");
        n = s.nextInt();
        s.nextLine(); 

        name = new String[n];
        price = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter name of product " + (i + 1) + ":");
            name[i] = s.nextLine();

            System.out.println("Enter price of product " + (i + 1) + ":");
            price[i] = s.nextInt();
            s.nextLine(); 
        }

        int total = 0;
        for (int i = 0; i < n; i++) {
            total += price[i];
        }

        if (total < 500) {
            int discount = (total * 20) / 100;
            total = total - discount;
            System.out.println("Discount applied: 20%");
        }

        System.out.println("Total price after discount (if any): " + total);
        new Pro(name,price,n);
    }

   
    public Pro(String name [],int price [],int n) 
    {
        System.out.println("Product details:");
        for (int i = 0; i < n; i++) {
            System.out.println(name[i] + " - " + price[i]);
        }
    }

    public static void main(String[] args) {
        new Pro();
    }
}