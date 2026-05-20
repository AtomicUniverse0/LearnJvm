package ch1;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class HeapOOMTest {
    @Test
    public void testHeapOOM(){
        List<Integer> list = new ArrayList<>();

        Integer i = 0;
        while(true){
            list.add( Integer.valueOf( i.intValue() ) );
            ++i;
        }
    }
}
