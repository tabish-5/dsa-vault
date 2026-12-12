package StriverATZ.StackQueues.hard;

import java.util.ArrayList;

public class OnlineStockSpan {
    ArrayList<Integer> al = new ArrayList<>();
    public OnlineStockSpan() {
    }
    
    public int next(int price) {
        al.add(price);
        int res = 0;
        int i = al.size();
        while(--i >= 0){
            if(al.get(i) <= price) res++;
            else break;
        }
        return res;
    }
}
