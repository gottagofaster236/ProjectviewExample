package com.example.a;

import com.example.b.B;

public class A {
    public void usesB() {
        B b = null;
        var c = b.getC();  // Compiles because var
    }
}
