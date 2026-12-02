import java.util.HashMap;

class MinimumWindowSubstring {
    public String minWindow(String s, String t) {
        int left =0, right =-1;
        HashMap<Character, Integer> hm = new HashMap<>();
        for (char ch : t.toCharArray()) {
            hm.put(ch, hm.getOrDefault(ch, 0) -1);
        }
        int fl=0,fr=0, min = Integer.MAX_VALUE;
        char temp;
        while(++right < s.length()){
            temp = s.charAt(right);
            hm.put(temp, hm.getOrDefault(temp, 0) +1);
            if(check(hm)){
                while (true) {
                    hm.put(s.charAt(left), hm.get(s.charAt(left)) -1);
                    left++;
                    if (hm.get(s.charAt(left -1)) <0) break;
                }
                if(min > right - left){
                    fl = left -1;
                    fr = right+1;
                    min = right - left;
                }
            }
        }
        System.out.println(fl+" "+ fr);
        return s.substring(fl, fr);
    }

    boolean check(HashMap<Character, Integer> hm){
        for (char e : hm.keySet()) if (hm.get(e) < 0) return false;
        return true;
    }
}