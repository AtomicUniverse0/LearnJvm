package com.lly.ch9.hackSystem;

import java.lang.reflect.Method;

public class JavaClassExecutor {
    public static String execute(byte[] classBytes){
        // 1. 修改类字节，将System替换为HackSystem
        ClassModifier cm = new ClassModifier(classBytes);
        cm.modifyConstantUtf8Info("java/lang/System", "com/lly/ch9/hackSystem/HackSystem");

        // 2. 将修改后的字节转换为类
        HotSwapClassLoader loader = new HotSwapClassLoader();
        Class clazz = loader.loadBytes(cm.getClassBytes());

        // 3. 通过反射调用main方法
        try {
            Method main = clazz.getMethod("main", String[].class);
            main.invoke(null, (Object) new String[]{});
        } catch (Exception e) {
            e.printStackTrace(HackSystem.err);
        }

        return HackSystem.getBufferString();
    }
}