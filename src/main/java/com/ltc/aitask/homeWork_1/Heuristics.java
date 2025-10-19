package com.ltc.aitask.homeWork_1;
public class Heuristics {

    public static double hZero(Types.Node a, Types.Node b) {
        return 0.0;
    }

    public static double hEuclidean(Types.Node a, Types.Node b) {
        return Math.sqrt(Math.pow(a.x - b.x, 2) + Math.pow(a.y - b.y, 2));
    }

    public static double hManhattan(Types.Node a, Types.Node b) {
        return Math.abs(a.x - b.x) + Math.abs(a.y - b.y);
    }
}