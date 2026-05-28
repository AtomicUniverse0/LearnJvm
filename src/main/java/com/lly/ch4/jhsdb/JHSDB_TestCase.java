package com.lly.ch4.jhsdb;

public class JHSDB_TestCase {
    static class Test { // 如果没有static修饰，那么 Test 必须由一个 JHSDB_TestCase 实例来创建，每个Test的实例都会隐式地指向一个父类
        static ObjectHolder staticObj = new ObjectHolder();
        ObjectHolder instanceObj = new ObjectHolder();

        void foo() throws InterruptedException {
            ObjectHolder localObj = new ObjectHolder();
            System.out.println("done"); // 这里设一个断点

            Thread.sleep(600 * 1000);
        }
    }

    private static class ObjectHolder {}

    public static void main(String[] args) throws InterruptedException {
        Test test = new JHSDB_TestCase.Test();
        test.foo();
    }
}