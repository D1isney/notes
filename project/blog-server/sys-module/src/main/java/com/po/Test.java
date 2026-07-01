package com.po;

public class Test {
    private static int a = 1;
    public static void test(){
        int c = 1;
        while (a == 1){
            System.out.println();
            c++;
        }
        System.out.println(c);
    }
    public static void main(String[] args) throws InterruptedException {
        new Thread(Test::test).start();
        Thread.sleep(10000L);
        a = 2;
        System.out.println("...");


        int a = 1;
        int b = 1;
        a = 2;
    }
}
