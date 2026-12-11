class Solution {
    public int candyDistribution(int ad, int ch) {
        int x = ad , y = ch;
        int time = 0;
        while(true){
            int total_ch = y+1;
            int aCandy = 4 , cCandy = 8;
            if(x < 4){
                cCandy += (4-x);
            }
            if(total_ch < 8){
                aCandy += (8-y);
            }
            int adultServe = Math.min(x , aCandy);
            int childServed = Math.min(total_ch , cCandy);
            if(childServed == total_ch){
                return time;
            }
            x -= adultServe;
            y -= childServed;
            time += 5;
        }
    }
}