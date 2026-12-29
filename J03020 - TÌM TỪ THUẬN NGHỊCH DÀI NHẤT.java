/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package on_cuoi_ki;

import java.io.*;
import java.util.*;

/**
 *
 * @author ManhNTzz
 */
public class Main {
    public static boolean check(String s) {
        char a[] = s.toCharArray();
        for (int i = 0; i <= a.length / 2; i++) {
            if (a[i] != a[a.length - i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        String res = "";
        while (sc.hasNext()) {
            String s = sc.next();
            if (check(s)) {
                if (s.length() >= res.length()) {
                    res = s;
                    map.put(s, map.getOrDefault(s, 0) + 1);
                }
            }
        }
        for (String key : map.keySet()) {
            if (res.length() == key.length()) {
                System.out.println(key + " " + map.get(key));
            }
        }
        sc.close();
    }
}