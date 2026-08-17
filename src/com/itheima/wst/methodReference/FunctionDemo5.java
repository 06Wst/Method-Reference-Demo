package com.itheima.wst.methodReference;

import com.itheima.wst.classDrmo.Far;

import java.util.ArrayList;
import java.util.Collections;

public class FunctionDemo5 extends Far {
    public static void main(String[] args) {
        //调用父类成员方法的方法引用实现

        ArrayList<String> l1=new ArrayList<>();
        Collections.addAll(l1,"asdf","b","c","asdcv");

        new FunctionDemo5().extracted(l1);
    }

    private void extracted(ArrayList<String> l1) {
        l1.stream()
                .filter(super::solve)
                .forEach(s-> System.out.print(s+" "));
    }
}
