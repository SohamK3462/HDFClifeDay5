package com.masai.main;

import com.masai.entity.Addition;
import com.masai.entity.Multi;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Addition add = new Addition();
        System.out.println(add.operate(3,4));

        Multi mul = new Multi();
        System.out.println(mul.operate(2,3));
    }
}