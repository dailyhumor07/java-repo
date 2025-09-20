import java.util.Scanner;
public class banking {
    public static void main(String[] args)
{
   
    
    Scanner scanner= new Scanner(System.in);
    
double balance=4000;

    //MEnu
     System.out.println("press 1 to check  balance");

    System.out.println("press 2 to deposit money");
    System.out.println("press 3 to withdraw money");
    System.out.println("press 4 to exit");
    //func menu , to use in while
  
//var declare
System.out.println("press a number(1-4)");
    int choice=scanner.nextInt();
    while(choice!=4){
    switch(choice){
        case 1 :
        System.out.println("the balance is:");
        System.out.println(balance(balance));
        menu();
        System.out.println("press a number(1-4)");
         choice=scanner.nextInt();

        break;

        case 2  : 
        System.out.println("deposit");
         System.out.println("enter the amount you want to deposit");
        double amtAdded=scanner.nextDouble();
        System.out.println(deposit(balance,amtAdded));
        menu();
        System.out.println("press a number(1-4)");
         choice=scanner.nextInt();
        break;


        case 3 : System.out.println("withdraw");
          System.out.println("enter the amount you want to withdraw");
        double amtWithdrew=scanner.nextDouble();
        withdraw(amtWithdrew,balance);
        menu();
        System.out.println("press a number(1-4)");
         choice=scanner.nextInt();
        break;


/*case 4 nhi likhe to bhi chlta bcz kaise bhi if choice 4 dalte, loop exit hota, toh while
ke andar jo h woh run hi nhi hota */
        case 4 : System.out.println("thanks for using our system");
        break;
        default : System.out.println("invalid choice");
         menu();
        System.out.println("press a number(1-4)");
         choice=scanner.nextInt();
    }
}
System.out.println("thanks for using our system");

     
    


    scanner.close();
}    
  static void menu(){//tried to declare in public static void, forgot 2nd wale se function start hote
    System.out.println("press 1 to check  balance");

    System.out.println("press 2 to deposit money");
    System.out.println("press 3 to withdraw money");
    System.out.println("press 4 to exit");
    }
static double balance(double balance){
    
    return balance;
}
static double  deposit(double balance,double amtAdded){
    return amtAdded+balance;
    
}
static void  withdraw(double amtWithdrew,double balance){
    if(amtWithdrew<balance){
    System.out.printf("balance left=%f",balance-amtWithdrew);
    }

    if(amtWithdrew==balance){
    System.out.println("balance left="+0);
    }
    else{
         System.out.println("insufficient balance");
    }
    
}
}
