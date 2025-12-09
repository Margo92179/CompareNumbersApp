package com.example.comparenumbers;

import java.util.ArrayList;

public class ComparisonList {
    ArrayList<Comparison> compList = new ArrayList<Comparison>();

    public ComparisonList() {
        compList.add(new Comparison(1, 2, R.drawable.tick, R.drawable.x));  // 1<2 TRUE -> tick
        compList.add(new Comparison(3, 1, R.drawable.tick, R.drawable.x));  // 3<1 FALSE -> x
        compList.add(new Comparison(5, 7, R.drawable.tick, R.drawable.x));  // 5<7 TRUE -> tick
        compList.add(new Comparison(4, 4, R.drawable.tick, R.drawable.x));  // 4<4 FALSE -> x
    }

    public ArrayList<Comparison> getList() {
        return compList;
    }
}

