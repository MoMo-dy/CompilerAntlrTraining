package antlrVisitor.expression;

import antlrVisitor.ExprBaseVisitor;
import antlrVisitor.ExprParser;

import java.util.ArrayList;
import java.util.List;

public class AntlrToProgram extends ExprBaseVisitor<Program> {
    public List<String> semanticErrors; // to be accessed by main
    @Override
    public Program visitProgram(ExprParser.ProgramContext ctx) {
        Program prog = new Program();
        semanticErrors = new ArrayList<String>();

        AntlrToExpression exprVisitor = new AntlrToExpression(semanticErrors);

        for(int i = 0; i < ctx.getChildCount(); i++){
            if (i == ctx.getChildCount() -1){
                // last child of the start symbol prog is EOF (end of file)
                // do not visit this child and attempt to convert it to an expression
                continue;
            }
            prog.addExpression(exprVisitor.visit(ctx.getChild(i)));
        }
        return prog;
    }
}
