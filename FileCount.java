import java.io.*;
import java.util.*;
class FileCount{
    public static void main(String [] args){
    Scanner sc=new Scanner (System.in);
    String name=sc.nextLine().toLowerCase();
    String [] w=name.split("\\s+");
    HashMap<String,Integer>map=new HashMap<>();
    for(String word:w){
        map.put(word,map.getOrDefault(word,0)+1);
    }
    System.out.println("frequiencies");
    for(String word:map.keySet()){
        System.out.println(word+" : "+map.get(word));
    }
    
    }
    }
