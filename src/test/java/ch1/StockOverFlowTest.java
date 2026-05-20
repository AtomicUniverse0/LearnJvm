package ch1;

import org.junit.jupiter.api.Test;

public class StockOverFlowTest {
    private int stackLength = 1;

    public void digui(){
        ++stackLength;
        digui();
    }

    private void dontStop(){
        while(true){}
    }

    @Test
    public void InfinityCalltest(){
        try {
            digui();
        }catch (Throwable e){
            System.out.println("stack length: " + stackLength);
            e.printStackTrace();
        }
    }

    @Test
    public void multiThreadStackOverFlowTest(){
        while(true){
            Thread t = new Thread(new Runnable() {
                @Override
                public void run() {
                    dontStop();
                }
            });

            t.start();;
        }
    }

    public static void main(String[] args) {
        String str1 = new StringBuilder("计算机").append("软件").toString();
        System.out.println(str1.intern() == str1);
        String str2 = new StringBuilder("ja").append("va").toString();
        System.out.println(str2.intern() == str2);
    }
}
