package Array.AST;

import java.util.ArrayList;
import java.util.List;

public class ArrayInteger extends Array{
    List<Integer> integers;

    public ArrayInteger(){
        this.integers = new ArrayList<>();
    }

    public void addChild(int num){
        this.integers.add(num);
    }

    public String toString(){
        return "ArrINT " + this.integers;
    }
}
