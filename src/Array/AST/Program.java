package Array.AST;

import java.util.ArrayList;
import java.util.List;

public class Program{
    List<Array> arrays;

    public Program(){
        this.arrays = new ArrayList<>();
    }

    public void addArray(Array arr){
        this.arrays.add(arr);
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        for(Array arr : this.arrays){
            sb.append(arr);
            sb.append("\n");
        }
        return sb.toString();
    }
}
