package org.example;

public class Number3Homework {
    public static void main(String[] args) {
        int [] array = {13,8,27,16,14,99,55,44,33,22,11,42};
        for (int i = 0; i < array.length; i++){
            if (i == 5) continue;
            System.out.println(array[i]);
        }
    }
}
