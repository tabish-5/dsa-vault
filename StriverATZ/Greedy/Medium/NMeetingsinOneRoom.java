package StriverATZ.Greedy.Medium;

public class NMeetingsinOneRoom {
    public int maxMeetings(int[] start, int[] end) {
       //your code goes here
       int temp, max =0;
       for(int i = 0; i< end.length; i++){
        for(int j = 0; j < i; j++){
            if(end[i] < end[j]){
                temp = end[i];
                end[i] = end[j];
                end[j] = temp;
                temp = start[i];
                start[i] = start[j];
                start[j] = temp;
            }
        }
            max = Math.max(max, end[i]);
       }

       int last = 0;
       temp = 0;
       for(int i = 0; i < end.length; i++){
        if(start[i] > last){
            temp++;
            last = end[i];
        }
       }

       return temp;

    }
}
