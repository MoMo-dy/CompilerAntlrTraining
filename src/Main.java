
import antlrVisitor.ExprLexer;
import antlrVisitor.ExprParser;
import antlrVisitor.expression.AntlrToProgram;
import antlrVisitor.expression.ExpressionProcessor;
import antlrVisitor.expression.Program;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        if(args.length != 1){
            System.out.println(Arrays.toString(args));
            System.err.println("Usage: file name");
            return;
        }
        String fileName = args[0];
        ExprParser parser = getParser(fileName);

        // tell antlr to build parse tree
        // parse from the start symbol 'prog'
        ParseTree antlrAST = parser.prog();
        // Create a visitor for converting the parse tree into Program/Expression object
        AntlrToProgram progVisitor = new AntlrToProgram();
        Program prog = progVisitor.visit(antlrAST);

        if(progVisitor.semanticErrors.isEmpty()){
            ExpressionProcessor ep = new ExpressionProcessor(prog.expressions);
            for(String evaluation : ep.getEvaluationResults()){
                System.out.println(evaluation);
            }
        } else {
            for (String err : progVisitor.semanticErrors){
                System.out.println(err);
            }
        }

    }
    /*
    *  Here types of parser and lexer are specific to the
    *  grammar name Expr.g4
    * */
    private static ExprParser getParser(String fileName){
        ExprParser parser = null;

        try {
            CharStream input = CharStreams.fromFileName(fileName);
            ExprLexer lexer = new ExprLexer(input);
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            parser = new ExprParser(tokens);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return parser;
    }
}