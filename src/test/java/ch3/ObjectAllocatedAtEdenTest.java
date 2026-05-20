package ch3;

import org.junit.jupiter.api.Test;

public class ObjectAllocatedAtEdenTest {
    private static final int _1MB = 1024 * 1024;

    @Test
    public void test(){
            // 对象一般运行在Eden区域
        byte[] b1 = new byte[2 * _1MB];
        byte[] b2 = new byte[2 * _1MB];
        byte[] b3 = new byte[2 * _1MB];
        byte[] b4 = new byte[4 * _1MB];
    }
}
