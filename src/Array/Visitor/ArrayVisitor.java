package Array.Visitor;

import Array.AST.Array;
import Array.AST.ArrayInteger;
import Array.AST.ArrayString;
import Array.AST.Program;
import Array.AntlrGrammar.ArrayParser;
import Array.AntlrGrammar.ArrayParserBaseVisitor;

public class ArrayVisitor extends ArrayParserBaseVisitor {
    @Override
    public Program visitArr(ArrayParser.ArrContext ctx) {
        Program program = new Program();
        for (int i = 0; i < ctx.arrDef().size(); i++) {
            program.addArray(visitArrDef(ctx.arrDef().get(i)));
        }
        return program;
    }

    @Override
    public Array visitArrDef(ArrayParser.ArrDefContext ctx) {
        return (Array) visit(ctx.arrBody());
    }

    @Override
    public Array visitArrayInteger(ArrayParser.ArrayIntegerContext ctx) {
        ArrayInteger arrayInteger = new ArrayInteger();
        for (int i = 0; i < ctx.ArrINT().size(); i++) {
            arrayInteger.addChild(Integer.parseInt(ctx.ArrINT().get(i).getText()));
        }
        return arrayInteger;
    }

    @Override
    public Array visitArrayString(ArrayParser.ArrayStringContext ctx) {
        ArrayString arrayString = new ArrayString();
        for(int i = 0; i < ctx.ArrSTR().size(); i++){
            arrayString.addChild(ctx.ArrSTR().get(i).getText());
        }
        return arrayString;
    }
}
