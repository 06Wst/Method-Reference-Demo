package com.itheima.wst.methodReference;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Consumer;
import java.util.function.Function;

public class FunctionDemo2 {
    public static void main(String[] args) {
        //引用静态方法
        ArrayList<String> l1=new ArrayList<>();
        Collections.addAll(l1,"1","3","6","5","4","8","7","2","9");

        //匿名内部类，将字符串转换为整数
        l1.stream()
                .map(new Function<String, Integer>() {
            @Override
            public Integer apply(String s) {
                return Integer.parseInt(s);
            }
        })
                .forEach(i-> System.out.print(i+" "));
        System.out.println();

        //方法引用，直接引用的Integer类的parseInt方法
        l1.stream()
                .map(Integer::parseInt)
                .forEach(i-> System.out.print(i+" "));
    }
}
