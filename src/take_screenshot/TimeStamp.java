package take_screenshot;

import java.text.SimpleDateFormat;
import java.util.Date;

public class TimeStamp {
    static void main(String[] args) {
        //Use SimpleDateFormat to create a timestamp.
        String timeStamp = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss").format(new Date());
        System.out.println(timeStamp);
    }
}
