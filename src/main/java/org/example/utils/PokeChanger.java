package org.example.utils;

import java.util.HashMap;
import java.util.Map;

public class PokeChanger {

    private int pointer = 0;

    private Map<Integer, Coordinates> cordMap = new HashMap<>();

    public PokeChanger(){
        cordMap.put(0, new Coordinates(90, 520));
        cordMap.put(1, new Coordinates(90, 570));
        cordMap.put(2, new Coordinates(90, 620));
        cordMap.put(3, new Coordinates(90, 670));
        cordMap.put(4, new Coordinates(90, 720));
        cordMap.put(5, new Coordinates(90, 760));
    }

    public Coordinates selectNextPoke(){
        if(pointer < 6){
            return cordMap.get(pointer++);
        }
        else{
            pointer = 0;
        }
        return cordMap.get(pointer);
    }

    public Coordinates selectPreviousPokemon(){
        if(pointer > 0){
            return cordMap.get(--pointer);
        }
        else{
            pointer = 5;
        }
        return cordMap.get(pointer);
    }
}
