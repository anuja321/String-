/*
23.WAP in C to print all word lenght in string .
 i/p: char s[20]= ”vector india pvt ”
 o/p: 6 5 3
 */

 import java.util.*;
 public class countAllWord{
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String[] word = str.split(" ");
    
        /*for(int i =0; i<word.length; i++){
            char []ch =word[i].toCharArray();
             int count =0;
            for (int j =0; j<ch.length; j++){
                count++;
            }
           
        System.out.print(count);
    */
        //good method
        for (int i = 0; i < word.length; i++) {
            System.out.print(word[i].length() + " ");
        }
         
        }
    }
 