package com.itheima.wst.methodReference;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.function.IntFunction;

public class FunctionDemo8 {
    public static void main(String[] args) {
        ArrayList<Integer> l1=new ArrayList<>();
        Collections.addAll(l1,1,2,3,4,5);

        //匿名内部类
        Integer[] arr = l1.stream()
                .toArray(new IntFunction<Integer[]>() {
                    @Override
                    public Integer[] apply(int value) {
                        return new Integer[value];
                    }
                });
        System.out.println(Arrays.toString(arr));

        //构造方法引用
        Integer[] arr2=l1.stream()
                .toArray(Integer[]::new);
        System.out.println(Arrays.toString(arr2));
    }
}
