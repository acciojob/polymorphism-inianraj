package com.driver;

public class Main {

    static class Product {

        public int product(int x, int y) {
            return x*y;
        }

        public  int product(int x, int y, int z) {
            return x*y*z;
        }

        public double product(double x, double y) {
            return x*y;
        }
    }

    public static void main(String[] args) {
        Product pr = new Product();

        System.out.println(pr.product(7,8));
        System.out.println(pr.product(7,8,9));
        System.out.println(pr.product(7.0,8.0));

    }

}