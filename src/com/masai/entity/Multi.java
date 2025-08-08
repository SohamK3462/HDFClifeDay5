package com.masai.entity;

public class Multi implements MathOperation{


    @Override
    public int operate(int a, int b) {
        return a*b;
    }
}
