package com.example.comparenumbers;

import java.io.Serializable;

public class Comparison implements Serializable {

    private int n1;
    private int n2;
    private int image1;  // Resource ID για tick (TRUE)
    private int image2;  // Resource ID για x (FALSE)

    public Comparison(int n1, int n2, int image1, int image2) {
        this.n1 = n1;
        this.n2 = n2;
        this.image1 = image1;
        this.image2 = image2;
    }

    public int getN1() {
        return n1;
    }

    public int getN2() {
        return n2;
    }

    public int getImage1() {
        return image1;
    }

    public int getImage2() {
        return image2;
    }

    public String getExpression() {
        return n1 + "<" + n2;
    }

    public String getFullExpression() {
        if (n1 < n2) {
            return getExpression() + " = " + "TRUE";
        } else {
            return getExpression() + " = " + "FALSE";
        }
    }

    public boolean checkExpression() {
        return n1 < n2;
    }
}