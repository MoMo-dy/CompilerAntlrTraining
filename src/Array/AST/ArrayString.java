package Array.AST;

import java.util.ArrayList;
import java.util.List;

public class ArrayString extends Array{
    List<String> strings;

    public ArrayString(){
        this.strings = new ArrayList<>();
    }

    public void addChild(String child){
        this.strings.add(child);
    }

    public String toString(){
        return "ArrSTR" + this.strings;
    }

}
