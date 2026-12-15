package Array;

import Array.AntlrGrammar.ArrayLexer;
import Array.AntlrGrammar.ArrayParser;
import Array.Visitor.ArrayVisitor;
import antlrVisitor.expression.Program;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTree;

import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        String path  = "src/Array/tests/test.txt";
        CharStream charStream = CharStreams.fromFileName(path);

        ArrayLexer arrayLexer = new ArrayLexer(charStream);
        CommonTokenStream token = new CommonTokenStream(arrayLexer);
        ArrayParser arrayParser = new ArrayParser(token);
        ParseTree ast = arrayParser.arr();

        ArrayVisitor arrayVisitor = new ArrayVisitor();


        System.out.println(arrayVisitor.visit(ast));

    }
}
