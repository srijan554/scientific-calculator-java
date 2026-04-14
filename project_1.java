package Projects;
import java.util.*;
class Calculator{
    void calc(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two numbers a and b :");
        double a=sc.nextDouble();
        double b=sc.nextDouble();


        System.out.println("\n===== SCIENTIFIC CALCULATOR =====");
        System.out.println("Press 1 → Addition (a + b)");
        System.out.println("Press 2 → Subtraction (a - b)");
        System.out.println("Press 3 → Multiplication (a * b)");
        System.out.println("Press 4 → Division (a / b)");
        System.out.println("Press 5 → Factorial (a! and b!)");
        System.out.println("Press 6 → Square (a^2 and b^2)");
        System.out.println("Press 7 → Square Root (a and b)");
        System.out.println("Press 8 → Trigonometric (sin, cos, tan)");
        System.out.println("Press 9 → Logarithm (log of a and b)");
        System.out.print("Enter your choice: ");

        int N=sc.nextInt();
        switch(N){
            case 1:
                System.out.print("addition of a and b :");
                System.out.println(a+b);
                break;
            case 2:
                System.out.print("subraction of a and b :");
                System.out.println(a-b);
                break;
            case 3:
                System.out.print("multiplication of a and b :");
                System.out.println(a*b);
                break;
            case 4:
                System.out.print("division of a and b :");
                if(b==0){
                    System.out.println("Zero division error");
                }else{
                    System.out.println(a/b);
                }
                break;
            case 5:
                System.out.print("factorial of a and b : ");
                if(a>0 && b>0 && a==(int)a && b==(int)b){
                    int n=(int)a;
                    int m=(int)b;
                    int fact1=1;
                    int fact2=1;
                    for(int i=1;i<=n;i++){
                        fact1*=i;
                    }
                    for(int i=1;i<=m;i++){
                        fact2*=i;
                    }
                    System.out.println(fact1+" "+fact2);
                }else{
                    System.out.println("invalid number entered");
                }
                break;
            case 6:
                System.out.print("square of a and b :");
                System.out.println(Math.pow(a,2)+" "+Math.pow(b,2));
                break;
            case 7:
                System.out.print("square root of a and b :");
                System.out.println(Math.sqrt(a)+" "+Math.sqrt(b));
                break;
            case 8:
                System.out.println("value of a and b in sin :"+Math.sin(Math.toRadians(a))+" "+Math.sin(Math.toRadians(b)));
                System.out.println("value of a and b in cos :"+Math.cos(Math.toRadians(a))+" "+Math.cos(Math.toRadians(b)));
                System.out.println("value of a and b in tan :"+Math.tan(Math.toRadians(a))+" "+Math.tan(Math.toRadians(b)));
                break;
            case 9:
                System.out.println("log value of a and b :"+Math.log10(a)+" "+Math.log10(b));
                break;
            default:
                System.out.println("Invalid number pressed");
        }
    }
}

public class project_1 {
    public static void main(String[] args) {
        Calculator c=new Calculator();
        c.calc();

    }
}
