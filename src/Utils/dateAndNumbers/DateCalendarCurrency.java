/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package Utils.dateAndNumbers;

import java.text.DateFormat;
import java.text.NumberFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/**
 *
 * @author Youans
 */
public class DateCalendarCurrency {

    public static void main(String[] asa) {
        Locale loc=new Locale("ar", "EG");
        NumberFormat nf=NumberFormat.getCurrencyInstance(loc);
        String s=nf.format(123);
        System.out.println("Currency   "+s);
        Date d=Calendar.getInstance().getTime();
        DateFormat df=DateFormat.getDateInstance(DateFormat.FULL,loc);
        System.out.println("Egyptian Date "+df.format(d));
        
    }
}
