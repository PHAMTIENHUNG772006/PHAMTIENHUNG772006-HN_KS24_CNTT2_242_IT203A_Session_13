package demo_knowlege;

import java.util.List;

public class Demo1 {
    public static void main(String[] args) {
       Manager<Integer> managers = new Manager<>();
       managers.setItem(12);

        System.out.println(managers.getItem());;
    }
}
