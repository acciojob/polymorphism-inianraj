package com.driver;

public class Main {
    public static void main(String[] args) {
        Product pr = new Product();

        System.out.println(pr.product(7,8));
        System.out.println(pr.product(7,8,9));
        System.out.println(pr.product(7.0,8.0));

    }

}