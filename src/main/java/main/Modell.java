package main;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Modell {
private List<Termek> termekek;
public Modell(){
    termekek = new ArrayList<>();
}
public void fileBeolvasas(String fajlnev){

    try {
        List<String> sorok = Files.readAllLines(Path.of(fajlnev));
        for (String sor : sorok) {
            String[] adatok = sor.trim().split("\\s+");
            Termek t = new Termek(adatok[0], Integer.parseInt(adatok[1]));
            termekek.add(t);
        }
    } catch (Exception e) {
        throw new RuntimeException("Hiba a fájl beolvasásakor! " + fajlnev + " " + e);
    }
}
public int max(){
    int max = 0;
    for (Termek termek : termekek) {
        if (termek.getAr() > max) {
            max = termek.getAr();
        }
    }
    return max;
}

public Set<String> kulonbozo(){
    TreeSet<String> termekkodok = new TreeSet<>();
    for (Termek termek : termekek) {
        termekkodok.add(termek.getKod());
    }
    return termekkodok;
}
public Map<String, Float> atlagar(){
   Map<String, Integer> osszeg = new HashMap<>();
   Map<String, Integer> db = new HashMap<>();

   for (Termek termek : termekek){
       String kod = termek.getKod();
       int ar = termek.getAr();
       osszeg.put(kod, osszeg.getOrDefault(kod, 0)+ ar);
       db.put(kod, db.getOrDefault(kod, 0)+1);

   }
   Map<String, Float> atlag = new TreeMap<>();
   for (String kod: osszeg.keySet()){
       float atlagErtek = (float) osszeg.get(kod)/db.get(kod);
       atlag.put(kod, atlagErtek);
   }
   return atlag;

}
public  Map<String, Float> emeles(){
   return emeles(10);
}

public Map<String, Float> emeles(int szazalek){
    Map<String, Float> emeltarak = new HashMap<>();
    for (Termek termek : termekek){
       float ujar = (float) termek.getAr() * ((float) szazalek /100 + 1);
       emeltarak.put(termek.getKod(), ujar);
    }
    return emeltarak;
}

}
