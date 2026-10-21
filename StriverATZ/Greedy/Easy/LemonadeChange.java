package StriverATZ.Greedy.Easy;

public class LemonadeChange {
    public boolean lemonadeChange(int[] bills) {
        int five =0, ten =0;

        for (int i : bills) {
            if (i == 5) {
                five++;
            }else if( i == 10){
                if (five ==0) {
                    return false;
                }
                ten++;
                five--;
            }else if(i ==20){
                if(five ==0 || (five < 3 && ten ==0 )){
                    return false;
                }

                if (ten > 0) {
                    ten--;
                    five--;
                }else{
                    five -= 3;
                }
            }
        }

        return true;
    }
}
