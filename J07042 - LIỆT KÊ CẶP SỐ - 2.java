package test;

import java.io.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.*;

class Pair implements Serializable, Comparable<Pair> {
    private int first, second;

    public Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }

    public int getFirst() {
        return first;
    }

    public int getSecond() {
        return second;
    }

    @Override
    public int compareTo(Pair o) {
        return this.first - o.first;
    }

    @Override
    public String toString() {
        return "(" + first + ", " + second + ")";
    }
}

public class Main {
    private static int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(new FileInputStream("DATA.in")));
        @SuppressWarnings("unchecked")
        ArrayList<Pair> arr = (ArrayList<Pair>) ois.readObject();
        ois.close();

        TreeSet<Pair> set = new TreeSet<>((a, b) -> {
            if (a.getFirst() != b.getFirst()) {
                return Integer.compare(a.getFirst(), b.getFirst());
            }
            return Integer.compare(a.getSecond(), b.getSecond());
        });

        for (Pair p : arr) {
            if (p.getFirst() < p.getSecond() && gcd(p.getFirst(), p.getSecond()) == 1) {
                set.add(p);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (Pair p : set) {
            sb.append(p).append("\n");
        }
        System.out.print(sb);
    }
}