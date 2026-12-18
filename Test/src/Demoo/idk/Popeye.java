package Demoo.idk;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class Popeye {
    public static void main(String[] args) {

        LinkedList<Integer> num = new LinkedList<>(List.of(21, 12, 12, 21, 43, 45, 6, 4756, 7, 878, 78, 78, 78, 87));
        try{
            for (int i = 1; i < num.size(); i++ ) {
                System.out.println(num.get(i));

            }
        }
            catch(Exception e){
                System.out.println(e);
            }
            //
//        Iterator<Integer> it = num.iterator();
//        while (it.hasNext()) {
//            System.out.println(it.next());
    }
}