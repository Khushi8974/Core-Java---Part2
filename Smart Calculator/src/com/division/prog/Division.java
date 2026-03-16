package com.division.prog;

public class Division {
	// Static method (2 arguments)
    public static double divide(int a, int b) {
        if (b == 0) return 0;
        return (double) a / b;
    }

    // Non-static method (3 arguments)
    public double divideThree(int a, int b, int c) {
        if (b == 0 || c == 0) 
        return 0;
        return (double) a / b / c;
    }
}
