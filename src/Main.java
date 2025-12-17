import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
//        int a = 10;
//        int b = a++ + ++a;
//        System.out.println(b); //answer is 22
//        System.out.println(10+20+"java");//answer is 30java
//        System.out.println("java"+10+20); //answer is java1020
//        System.out.println(20+20+"java"+(30+40));//40java70
//        System.out.println("Java" + 10 + 20 + 30);//java102030
//        System.out.println("result"+10/2+10);//result510
//        System.out.println(10+20+""+30+40);//303040
//        System.out.println("sum ="+10+20);//sum=1020
//        final int x =10;
//        x=20;
//       System.out.println(x);
        Scanner  sc =new Scanner(System.in);
        System.out.println("enter first number");
        int a = sc.nextInt();
       for(int i=1;i<=10;i++){
           System.out.println(a+"*"+i+"="+a*i);
       }

    }
    }