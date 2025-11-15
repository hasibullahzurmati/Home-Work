
package javaapplication69;

public class JavaApplication69 {

   
    public static void main(String[] args) {
        // TODO code application logic here
        long total_milli_second = System.currentTimeMillis();
        long total_second = total_milli_second/1000;
        long currentsecond = total_second%60;
        long total_minute = total_second/60;
        long currentminute = total_minute%60;
        long total_hour = total_minute/60;
        long currenthour = total_hour%24;
        
        System.out.println(currenthour+":"+currentminute+":"+currentsecond);
                
    }
    
}
