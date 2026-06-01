/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.palindromeisstring;

/**
 *
 * @author mathi
 */
public class Palindromeisstring {
     public static boolean ispalindrome(String s){
         for(int i=0;i<s.length()/2;i++){
             if(s.charAt(i)!=s.charAt(s.length()-1-i)){
                 return false;
             }
         }
         return true;
     }
     
   public static void main(String[] args) {
    System.out.println(ispalindrome("racecar"));
}}
