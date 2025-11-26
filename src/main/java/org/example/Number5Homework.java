package org.example;

public class Number5Homework {
    public static void main(String[] args){
        String text = "მე მიყვარს ტესტირება";
        int consonant = 0;
        int i = 0;
        while(i < text.length()){
            char ch = text.charAt(i);
            if (!(ch == 'ა' || ch == ' ' || ch == 'ე' || ch == 'ი' || ch == 'ო' || ch == 'უ')){
                consonant++;
            }
            i++;
        }
        System.out.println("თანხმოვნების რაოდენობაა " + consonant);
    }
}
