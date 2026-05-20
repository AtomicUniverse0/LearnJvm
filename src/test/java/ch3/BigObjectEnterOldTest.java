package ch3;
import org.junit.jupiter.api.Test;

public class BigObjectEnterOldTest {

    @Test
    public  void test() {

        int _1MB = 1024 * 1024;
        // 大对象直接进入老年代
        byte[] b1 = new byte[4 * _1MB];
    }
}
