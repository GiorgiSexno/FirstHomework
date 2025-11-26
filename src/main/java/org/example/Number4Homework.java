package org.example;

public class Number4Homework {
    public static void main(String[] args){
        String text = "მე მიყვარს ტესტირება";
        int vowels = 0;

        for (int i = 0; i < text.length(); i++){
            char ch = text.charAt(i);
            if (ch == 'ა' || ch == 'ე' || ch == 'ი' || ch == 'ო' || ch == 'უ'){
                vowels++;
            }
        }
        System.out.println("ხმოვნების რაოდენობაა " + vowels);
    }
}
