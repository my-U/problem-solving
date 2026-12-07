import java.util.*;

class Solution {
    public int solution(String A, String B) {
        int answer = -1;
        int length = A.length();
        
        for(int i = 0; i < length; i++) {
            char[] alist = A.toCharArray();
            char last = alist[alist.length - 1];
            String newA = "";
            newA += String.valueOf(last);
            
            if (A.equals(B)) return i;
            
            for(int j = 0; j < length - 1; j++) {
                newA += alist[j];
            }
            
            A = newA;
        }
        
        return answer;
    }
}