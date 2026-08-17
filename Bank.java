
// Class name and constructor name is same
// No return type
// two diff types of constructor default and parameterised

import java.util.*;

public class bank {

  String accountHolderName;
  long accountNumber;
  String accountType;
  double accountBalance;  

  bank(String name,long accNo, String type, double balance){
      accountHolderName=name;
      accountNumber=accNo;
      accountType=type;
      accountBalance=balance;      
    }



  void display(){
    System.out.println("Name of the Account Holder: "+ accountHolderName);
    System.out.println("Account Number: "+ accountNumber);
    System.out.println("Account Type: "+ accountType);
    System.out.println("Account Balance: "+ accountBalance);
  }
  void withdraw(){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the amount you want to withdraw (Rs): ");
    double withdrawal=sc.nextDouble();
    if(withdrawal>accountBalance){
      System.out.println("Insufficient Balance!");
      System.out.println("Current Balance: Rs."+ accountBalance);
    }
    else{
      System.out.println("Withdrawal of Rs."+withdrawal+" was successful!");
      accountBalance-=withdrawal;
      System.out.println("Current Balance: Rs."+ accountBalance);
    }
  }
  void deposit(){
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter the amout you want to deposit (Rs): ");
    double deposit_amount=sc.nextDouble();
    System.out.println("Sucessfully Deposited Amount of Rs."+deposit_amount);
    accountBalance+=deposit_amount;
    System.out.println("Current Balance: Rs."+accountBalance);
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
        bank josvin=new bank("Josvin",1234556677,"Savings",5000);
    int var=1;
    while(var!=0){
      System.out.println("***********************");
      System.out.println("USER MENU");
      System.out.println("***********************");
      System.out.println("1.To Display Details");
      System.out.println("2.To Withdraw");
      System.out.println("3.To Deposit");
      System.out.println("0.To Quit from MENU");
      System.out.println("***********************");
      var=sc.nextInt();
      switch(var){
        case 1: josvin.display();break;
        case 2: josvin.withdraw();break;
        case 3: josvin.deposit();break;
        case 0: var=0;break;
        default: System.out.println("Enter a Valid number");
      }
    }
  }
}

