package test3;
import java.util.*;
public class Test3 {

    public static void main(String[] args) {
        
        LinkedList<Integer> qayis=new LinkedList<>();
        qayis.add(1);
        qayis.add(2);
        qayis.add(3);
        System.out.println(qayis);
        int[] khalid=new int[qayis.size()];
        for(int i=0;i<khalid.length;i++){
        khalid[i]=qayis.get(i);
       }
        int count=0;
        for(int i=khalid.length-1;i>=0;i--){
        qayis.set(count, khalid[i]);
        count++;
        }
        System.out.println(qayis);
        
    }
    
}
