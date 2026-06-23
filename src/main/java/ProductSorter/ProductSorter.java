package ProductSorter;

import java.util.ArrayList;
import java.util.List;

public class ProductSorter {

    static class Product {
        public String Title;
        public double Price;

        public Product(String title, double price) {
            this.Title = title;
            this.Price = price;
        }
    }

    public List<Product> sort(List<Product> products) {
        List<Product> result = new ArrayList<>();

        int size = products.size();

        for (int i = 0; i < size; i++) {
            int minIndex = 0;

            for (int j = 1; j < products.size(); j++) {
                if (products.get(j).Price < products.get(minIndex).Price) {
                    minIndex = j;
                }
            }

            result.add(products.get(minIndex));
            products.remove(minIndex);
        }

        return result;
    }

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", 2500));
        products.add(new Product("Phone", 1200));
        products.add(new Product("Monitor", 800));

        ProductSorter sorter = new ProductSorter();
        List<Product> sorted = sorter.sort(products);

        for (Product product : sorted) {
            System.out.println(product.Title + " - " + product.Price);
        }
    }
}
