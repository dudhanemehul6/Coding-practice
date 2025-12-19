package streams;

import java.util.*;
import java.util.stream.Collectors;

public class SomeJavaSTreamsInterviewQuestions {

    public static void main(String[] args) {
        List<Product> productList = new ArrayList<>();
        productList.add(new Product("apple", "fruit", 110));
        productList.add(new Product("apple", "fruit", 210));
        productList.add(new Product("fan", "electronic", 1100));
        productList.add(new Product("banana", "fruit", 70));
        productList.add(new Product("ac", "electronic", 20000));

        //find duplicates product
        List<String> collect = productList.stream()
                .collect(Collectors.groupingBy(Product::getName, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .map(enry -> enry.getKey())
                .collect(Collectors.toList());

        System.out.println(collect);

        //find mopst expensive product

        Product product = productList.stream()
                .max(Comparator.comparingDouble(Product::getAmount))
                .get();

        System.out.println(product);

        // find most expensive product in each category

        Map<String, Optional<Product>> collect1 = productList.stream()
                .collect(Collectors.groupingBy(Product::getType, Collectors.maxBy(Comparator.comparingDouble(Product::getAmount))));


        System.out.println(collect1);
    }
}
