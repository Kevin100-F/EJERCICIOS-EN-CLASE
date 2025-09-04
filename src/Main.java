import java.util.*;

public class Main {
    public static void main(String[] args) {

        Random ale = new Random();
        int Suma = 0;
        int Suma2 = 0;
        for (int i = 1; i <= 100; i += 1) {
            int num1 = ale.nextInt((200 - 1) + 1) + 1;
            if (num1 % 2 == 0) {
                Suma += num1;
                System.out.println(Suma);
            } else {
                Suma2+=num1;
                System.out.println(Suma2);
            }
            System.out.println("La suma de los numeros pares es: "+ Suma);
            System.out.println("La suma de los numeros impares es: "+Suma2);
        }
    int suma= 0;
        for (int i=1; i<=100; i++){
            int num1 = ale.nextInt((200 - 1) + 1) + 1;
            suma += num1;
        }
        System.out.println("la suma de los numeros es:"+ suma);
    }
}