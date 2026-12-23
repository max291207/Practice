import java.util.Timer;
import java.util.TimerTask;

public class Countdown {
    public static void main(String[] args){
        Timer timer = new Timer();
        TimerTask task = new TimerTask(){
            int i = 10;
            @Override
            public void run(){
                if(i==0){
                    System.out.println("Time Out.");
                    timer.cancel();
                }
                else{
                    System.out.println(i);
                    i--;
                }
            }
        };
        timer.scheduleAtFixedRate(task, 0, 1000);
        }
        
    }
}
