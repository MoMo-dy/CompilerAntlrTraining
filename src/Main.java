import antlr.ExprLexer;
import antlr.ExprParser;
import antlrVisitor.expression.Program;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        if(args.length != 1){
            System.err.print("Usage: file name");
            return;
        }
        String fileName = args[0];
        ExprParser parser = getParser(fileName);

        // tell antlr to build parse tree
        // parse from the start symbol 'prog'
        ParseTree antlrAST = parser.prog();
        // Create a visitor for converting the parse tree into Program/Expression object
        Program progVisitor = new Program();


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