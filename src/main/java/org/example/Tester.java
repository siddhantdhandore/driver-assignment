package org.example;

import java.util.Arrays;
import java.util.PriorityQueue;

public class Tester {
    public static void main(String[] args){
        PriorityQueue<int[]> queue = new PriorityQueue<>(
                (a, b)->{
                    if (a[0] < b[0] || a[0]==b[0] && a[1] < b[1]){
                        return -1;
                    } else if (a[0] > b[0] || a[0] == b[0] && a[1] > b[1]){
                        return 1;
                    }
                    return 0;
                });

        queue.add(new int[]{27,1});
        queue.add(new int[]{20,3});
        queue.add(new int[]{25,2});
        queue.add(new int[]{20,4});

        queue.forEach(x -> System.out.println(Arrays.toString(x)));
    }
}
