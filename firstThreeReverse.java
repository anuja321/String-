/*
11. WAP in C to reverse first 3 letter from string .
 i/p: char s[10]=”gnidoc coding ”;
 o/p: ingdoc coding  */



import java.util.Scanner;

public class firstThreeReverse {
    public static void main (String []args){
        Scanner sc = new Scanner (System.in);
         String str = sc.nextLine();

         
        //Method Two-pointer swapping (In-place reverse)
            char[] arr = str.toCharArray();
            int i = 0, j = 2;
            while (i < j) {
                char temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                i++;
                j--;
            }
            System.out.println(new String(arr));
    
}
}