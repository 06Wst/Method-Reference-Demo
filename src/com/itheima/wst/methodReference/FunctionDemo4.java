package com.itheima.wst.methodReference;

import java.util.ArrayList;
import java.util.Collections;

public class FunctionDemo4 {
    public static void main(String[] args) {
        //本类的成员方法方法引用实现
        /*
        main方法是静态方法
        静态方法不存在this指向，因此静态方法中不能使用本类成员方法引用
         */
        ArrayList<String> l1=new ArrayList<>();
        Collections.addAll(l1,"a","b","c");
        new FunctionDemo4().solve(l1);           //因为solve方法是非静态方法，所以需要先创建对象，再调用方法
    }

    public void solve(ArrayList<String> l){
        l.stream()
                .forEach(this::print);
        System.out.println();
        System.out.println("solve方法执行完成，通过本类this成员方法print打印了集合中的所有元素");
    }

    public void print(String s){
        System.out.print(s+", ");
    }
}
