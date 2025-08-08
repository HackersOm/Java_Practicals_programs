// this is practical first Program to display particular day when date is entered using command line
// argument. E.g. C:\>javac Calendar.java
// C:\>java Calendar 28 08 2020
// The Day for given date is Friday

package com.ompkg;
import java.util.*;
class Calendar_prog{
    public static void main(String ... args){
        Calendar cal = Calendar.getInstance();
        if(args.length != 3 ){
            System.out.println("Please enter arguments in <day> <month> <year> formate");
            return ;
        }
            
        cal.set(Integer.parseInt(args[0]),Integer.parseInt(args[1]),Integer.parseInt(args[2]));
        findDay(cal.get(Calendar.DAY_OF_WEEK));

       
    }

    public static void findDay(int val){
        switch(val){
            case 0:
                System.out.println("The Day for given date is Sunday");
                break;
            case 1:
                System.out.println("The Day for given date is Monday");
                break;
            case 2:
                System.out.println("The Day for given date is Tuesday");
                break;
            case 3:
                System.out.println("The Day for given date is Wednesday");
                break;
            case 4:
                System.out.println("The Day for given date is Thursday");
                break;
            case 5:
                System.out.println("The Day for given date is Friday");
                break;
            case 6:
                System.out.println("The Day for given date is Saturday");
                break;
            default:
                System.out.println("Wrong Values");
                
        }
    }
}