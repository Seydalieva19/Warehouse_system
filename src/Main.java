public class Main{
    static void main() {

        Product p = new Product(100);
        int number = 50;

        p.updatePrice(number);

        System.out.println(p.price);
        System.out.println(number);

    }



}