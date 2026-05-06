import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        int a=20;
        int b=7;

        System.out.println("Dijeljenje: " + (double)a/b);
        System.out.println("Cijelobrojno dijeljenje: " + a/b); //cijelobrojno dijeljenje -> //
        System.out.println("Dijeljenje s ostatkom: " + a%b);

        int broj=521;
        System.out.println("Jedinice: " + broj%10);
        System.out.println("Desetice: " + (broj/10)%10);
        System.out.println("Stotice: " + broj/100);

        int c=broj%10;
        int d=(broj/10)%10;
        int e=broj/100;

        int suma=c+d+e;
        System.out.println("Suma znamenki je: " + suma);
        System.out.println("\n");

        Scanner sc=new Scanner(System.in);
        System.out.println("Unesi neki broj: ");
        int n=sc.nextInt();

        int varijabla=0;
        while(n>0){

            varijabla=varijabla+(n%10);
            n=n/10;
        }
        System.out.println("Suma znamenki je: "+varijabla);

    }
}
