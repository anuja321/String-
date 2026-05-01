import java.util.*;
public class frequent {
    public static void main(String []args ){
        Scanner sc = new Scanner (System.in );
        String str = sc.nextLine ();
        
    /*  //brutal force rule 
      int n = str.length();
        int maxFreq = -1;
        char ans = str.charAt(0);

        for (int i =0; i<n ;i++){
            int count=1;
            char ch = str.charAt(i);
            for (int j =i+1; j<n ; j++){
                if(str.charAt(j)== ch){count++;
                }if(count>maxFreq){
                    maxFreq=count;
                    ans= ch;

                }else if (count == maxFreq && ch <ans){
                    ans=ch;
                }
            }
        }
        if (maxFreq == 1) {
        System.out.println(1);
    } else {
        System.out.println(ans);
    }

        System.out.println(ans+" is a most frequentaly ask character");
       
        
*/   

           char result = frequent(str); 
            System.out.println(result);

    }
            /*   // sliding window
            public static char frequent(String str ){
                int n = str.length();
                int maxFreq =-1;
                char ans = str.charAt(0);
                char [] arr = str.toCharArray();
                Arrays.sort(arr);
                int i =0, j =0;
                while (j<n){
                    if(arr[i]== arr[j]){
                        j++;
                     } else{
                        int freq = j-i;
                        if(freq> maxFreq){
                            maxFreq =freq;
                            ans = arr[i];
                        }
                        i=j;

                    }

                }
                int freq =j-i;
                if(freq>maxFreq){
                    maxFreq = freq;
                    ans = arr[i];

                }
                return ans; 

    }
                */

            //Frequency array
            public static char frequent(String str ){
                int n = str.length();
                int []arr= new int [26];

                for (int i =0; i<n; i++){
                    char ch = str.charAt(i);
                    int idx = ch- 'a';
                    arr[idx]++;

                }
                int maxFreq = 0;
                char ans = str.charAt(0);
                for (int i =0; i<26; i++){
                      if (arr[i] > maxFreq) {
                    maxFreq= arr[i];
                    ans = (char )(i+97);

                      }
                }
                return ans;

                
            }



        }



    

