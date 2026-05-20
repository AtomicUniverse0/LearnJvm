package ch1;

import org.junit.jupiter.api.Test;
import sun.misc.Unsafe;

import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class DirectMemoryOOM {
    private static final int _1MB = 1024 * 1024;

    @Test
    public void test() throws NoSuchFieldException, IllegalAccessException {
        while(true){

            // 1. 通过反射获取 Unsafe 内部的 theUnsafe 字段
            Field unsafeField = Unsafe.class.getDeclaredField("theUnsafe");

            // 2. 修改访问权限
            unsafeField.setAccessible(true);

            // 3. 获取 Unsafe 实例
            Unsafe unsafe = (Unsafe) unsafeField.get(null);

            // 现在你可以愉快地分配堆外内存了
            while (true) {

                List<ByteBuffer> list = new ArrayList<>();
                while (true) {
                    // 这会触发 Bits.reserveMemory() 检查，从而受到 MaxDirectMemorySize 的限制
                    list.add(ByteBuffer.allocateDirect(_1MB));
                }
            }
        }
    }
}
