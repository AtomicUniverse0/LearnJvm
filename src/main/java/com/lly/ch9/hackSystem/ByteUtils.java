package com.lly.ch9.hackSystem;

import java.io.Serializable;

public class ByteUtils {

    public static int bytes2Int(byte[] classBytes, int constantPoolCountIndex, int len) {
        int start = constantPoolCountIndex;
        int end = constantPoolCountIndex + len;
        int num = 0;
        for(int idx = start; idx < end; ++idx){
            num <<= 8;
            num |= classBytes[idx];
        }

        return num;
    }

    public static String bytes2Str(byte[] classBytes, int offset, int length) {
        return new String(classBytes, offset, length);
    }

    public static byte[] Str2Bytes(String str) {
        return str.getBytes() ;
    }

    // 只能处理65535长度的字符串
    public static byte[] Int2Bytes(int length, int u2) {
        assert length >= 0 && length <= 65535;

        byte[] bytes = new byte[2]; // 大端编码
        bytes[1] = (byte) (length & 0xFF);
        bytes[0] = (byte) ((length >> 8) & 0xFF);

        return bytes;
    }

    /*
    * 将classBytes数组中从offset开始的len长度的字节替换为newLengthBytes数组中的字节
    * */
    public static byte[] replaceBytes(byte[] originalBytes, int offset, int len, byte[] newLengthBytes) {
        assert originalBytes.length > offset + len;
        if(newLengthBytes.length == len){ // 边界情况优化，无需创建新数组
            System.arraycopy(newLengthBytes, 0, originalBytes, offset, len);
            return originalBytes;
        }

        byte[] newBytes = new byte[originalBytes.length - len + newLengthBytes.length];
        System.arraycopy(originalBytes, 0, newBytes, 0, offset);
        System.arraycopy(newLengthBytes, 0, newBytes, offset, newLengthBytes.length);
        System.arraycopy(originalBytes, offset + len, newBytes, offset + newLengthBytes.length, originalBytes.length - offset - len);

        return newBytes;
    }
}
