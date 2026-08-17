package com.itheima.wst.methodReference;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class FunctionDemo1 {
    public static void main(String[] args) {
        Integer []arr1={1,2,3,4,5,9,8,6,7};

        //匿名内部类写法
        /*Arrays.sort(arr1, new Comparator<Integer>() {
            @Override
            public int compare(Integer o1, Integer o2) {
                return o2-o1;
            }
        });
        System.out.println(Arrays.toString(arr1));*/

        //lambda表达式写法，参数2为函数式接口
        /*Arrays.sort(arr1,(o1,o2)->o2-o1);
        System.out.println(Arrays.toString(arr1));*/

        //方法引用写法
        Arrays.sort(arr1,FunctionDemo1::compare);             //静态方法是通过类名调用，在方法引用中为类名：：方法名
        System.out.println(Arrays.toString(arr1));

    }
    public static int compare(Integer o1,Integer o2){
        return o2-o1;
    }
}
