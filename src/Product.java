public class Product {
    int price;

    public Product(int price) {
        this.price = price;
    }


    void updatePrice(int value){
        this.price = 200;
        value = 100;
    }
}
