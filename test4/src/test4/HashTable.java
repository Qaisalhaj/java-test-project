package test4;

public class HashTable {
private static int intitial_size = 10;
private HashEntry[]entries;

public HashTable(){
    
}
public HashTable(int intitial_size){
    entries = new HashEntry[intitial_size];
}

public int gethash(int key){
    return key%entries.length;
}
public void put(int k , String v){
    int hash = gethash (k);
    HashEntry h = new HashEntry(k, v);
    if (entries[hash] == null){
        entries[hash] = h;
    }
    else {
       HashEntry temp = entries[hash];
        while (temp.next != null){
            temp = temp.next;
        }
        temp.next = h;
    } 
}

}

   
 
    

   

