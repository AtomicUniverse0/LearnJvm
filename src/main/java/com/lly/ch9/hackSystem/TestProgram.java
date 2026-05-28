package com.lly.ch9.hackSystem;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class TestProgram {
    public static void main(String[] args) throws IOException {
        // 读入TestClass.class
        Path filePath = Path.of("./target/classes/com/lly/ch9/hackSystem/TestClass.class");
        System.out.println(filePath);
        byte[] classBytes = Files.readAllBytes(filePath);

        String res = JavaClassExecutor.execute(classBytes);

        System.out.println("执行结果：");
        System.out.println(res);
    }
}
