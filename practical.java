import java.util.Scanner;

public class practical {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("How many tickets do you want? ");
        int ticket_count = sc.nextInt();
         double total_price = 0;
        for(int i=1; i<= ticket_count; i++){
            System.out.println("--- Ticket "+ i +" ---");
            System.out.print("Enter age of buyer: ");
           int age = sc.nextInt();
           System.out.println("Choose seat type:\n1. Regular\n2. VIP\n3. Deluxe");
           System.out.print("your choice: ");
           int choice = sc.nextInt();
            if(age < 12){
            total_price += 50;
            }else if(age >= 12 && age <= 60){
            total_price += 100;
            }else if(age >60){
                total_price += 70;
            }
            switch(choice){
                case 1: total_price = total_price + 0; break;
                case 2: total_price = total_price + 5; break;
                case 3: total_price = total_price + 10; break;
            }

        }
        System.out.printf("total cost for tickets is %.2f\n", total_price);

    }
}