package com.lly.ch9.hackSystem;

/**
 * 用来将用户上传的类文件转换为类
 */
public class HotSwapClassLoader extends ClassLoader{

    public HotSwapClassLoader(){
        super( HotSwapClassLoader.class.getClassLoader() );
    }

    public Class loadBytes(byte[] classBytes){
        return defineClass(null, classBytes, 0, classBytes.length );
    }
}