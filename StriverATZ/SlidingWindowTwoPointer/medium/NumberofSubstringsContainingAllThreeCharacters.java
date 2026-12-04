import java.util.HashMap;

public class NumberofSubstringsContainingAllThreeCharacters {
    public int numberOfSubstrings(String s) {
        int left =0, right =-1, count= 0;
        HashMap<Character, Integer> hm = new HashMap<>();
        hm.put('a', -1);
        hm.put('b', -1);
        hm.put('c', -1);
        int n = s.length();
        char temp;
        while(++right < n){
            temp = s.charAt(right);
            hm.put(temp, hm.getOrDefault(temp, 0) +1);
            if(check(hm)){
                while (true) {
                    hm.put(s.charAt(left), hm.get(s.charAt(left)) -1);
                    left++;
                    count += n -right;
                    if (hm.get(s.charAt(left -1)) <0) break;
                }
            }
        }
        // System.out.println(fl+" "+ fr);
        return count;
    }

    boolean check(HashMap<Character, Integer> hm){
        for (char e : hm.keySet()) if (hm.get(e) < 0) return false;
        return true;
    }
}
