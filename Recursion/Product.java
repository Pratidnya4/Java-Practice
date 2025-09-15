package Recursion;

public class Product {
    public static void main(String[] args) {
        System.out.println(product(12345));
    }
    public static int product(int n){
        if(n%10 == n){
            return n;
        }
        return (n%10)*product(n/10);
    }
}
