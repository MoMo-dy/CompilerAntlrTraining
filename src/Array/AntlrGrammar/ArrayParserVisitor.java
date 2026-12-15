// Generated from C:/Users/mdala/Desktop/SELabs/AntlrTraining/src/Array/AntlrGrammar/ArrayParser.g4 by ANTLR 4.13.2
package Array.AntlrGrammar;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link ArrayParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface ArrayParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link ArrayParser#arr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArr(ArrayParser.ArrContext ctx);
	/**
	 * Visit a parse tree produced by {@link ArrayParser#arrDef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrDef(ArrayParser.ArrDefContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayInteger}
	 * labeled alternative in {@link ArrayParser#arrBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayInteger(ArrayParser.ArrayIntegerContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayString}
	 * labeled alternative in {@link ArrayParser#arrBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayString(ArrayParser.ArrayStringContext ctx);
}