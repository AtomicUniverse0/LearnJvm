package com.lly.ch9.hackSystem;

public class ClassModifier {

    public static final int CONSTANT_POOL_COUNT_INDEX = 8;
    public static final int U1 = 1;
    public static final int U2 = 2;
    public static final int TAG_CONSTANT_UTF8_INFO = 1;
    public static final int[] TAG_LENGTHS = {-1, -1, -1, 5, 5, 9, 9, 3, 3, 5, 5, 5, 5, -1, -1, 4, 3, 5, 5, 3, 3};

    private byte[] classBytes;

    // 不会对类字节做任何校验，希望别传进来啥奇怪的东西
    public ClassModifier(byte[] classBytes){
        this.classBytes = classBytes;
    }

    public byte[] getClassBytes() {
        return classBytes;
    }

    public void modifyConstantUtf8Info(String oldStr, String newStr){
        int constPoolElemCount = getConstPoolElemCount();
        int offset = CONSTANT_POOL_COUNT_INDEX + U2;

        for(int i = 0; i < constPoolElemCount; i++){
            int tag = ByteUtils.bytes2Int(classBytes, offset, U1);

            if(tag == TAG_CONSTANT_UTF8_INFO){
//                System.out.println("Found CONSTANT_Utf8_info at index " + i);
                int length = ByteUtils.bytes2Int(classBytes, offset+ U1, U2);
                offset += (U1 + U2);
                String currentStr = ByteUtils.bytes2Str(classBytes, offset, length);
//                System.out.println("Current string: " + currentStr);
                if(currentStr.equals(oldStr)){
                    // 替换掉长度和内容
                    byte[] newStrBytes = ByteUtils.Str2Bytes(newStr);
                    byte[] newLengthBytes = ByteUtils.Int2Bytes(newStrBytes.length, U2);
                    classBytes = ByteUtils.replaceBytes(classBytes, offset - U2, U2, newLengthBytes);
                    classBytes = ByteUtils.replaceBytes(classBytes, offset, length, newStrBytes);
                    return;
                }else{
                    offset += length;
                }

            }else{
                //TOOD: 它们的长度好像不一样，该怎么办？
                int len = TAG_LENGTHS[tag];
                assert len != -1;
                offset += len;
            }
        }

    }

    private int getConstPoolElemCount() {
        return ByteUtils.bytes2Int(classBytes, CONSTANT_POOL_COUNT_INDEX, U2);
    }
}
