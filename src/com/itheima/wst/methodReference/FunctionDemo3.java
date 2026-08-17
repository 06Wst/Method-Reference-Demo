package com.itheima.wst.methodReference;

import com.itheima.wst.classDrmo.StringOperation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Predicate;

public class FunctionDemo3 {
    public static void main(String[] args) {
        //成员方法的方法引用实现
        ArrayList<String> l1 = new ArrayList<>();
        Collections.addAll(l1, "avds", "abdsv", "csdfsdv", "coisd", "fsiodha", "asdi");

        //匿名内部类实现
        l1.stream()
                .filter(new Predicate<String>() {
                    @Override
                    public boolean test(String s) {
                        if (s.startsWith("a")) {
                            return true;
                        }
                        return false;
                    }
                })
                .filter(new Predicate<String>() {
                    @Override
                    public boolean test(String s) {
                        if (s.length() == 4) {
                            return true;
                        }
                        return false;
                    }
                })
                .forEach(s -> System.out.print(s + " "));
        System.out.println();

        //lambda表达式实现
        l1.stream()
                .filter(s->s.startsWith("a"))
                .filter(s->s.length()==4)
                .forEach(s-> System.out.print(s+" "));
        System.out.println();

        //其他类成员方法方法引用实现
        StringOperation sop=new StringOperation();
        l1.stream().filter(sop::strJudge).forEach(s-> System.out.print(s+" "));
        System.out.println();

        //本类中的成员方法方法引用实现，但是因为非静态，需要先创建对象
        l1.stream()
                .filter(new FunctionDemo3()::strJudge)
                .forEach(s-> System.out.print(s+" "));
        System.out.println();



    }

    public boolean strJudge(String s){
        return s.startsWith("a") && s.length()==4;
    }
}
