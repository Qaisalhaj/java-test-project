package test4;

public class HashEntry <E>{
      String value;
      int key;
      HashEntry next;
     
     public HashEntry (int k , String v){
         key = k;
         value = v;
         next = null;
     }

    @Override
    public String toString() {
        return "Node{" + "value=" + value + ", key=" + key + '}';
    }
     
}
