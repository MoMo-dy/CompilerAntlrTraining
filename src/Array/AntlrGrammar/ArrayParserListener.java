// Generated from C:/Users/mdala/Desktop/SELabs/AntlrTraining/src/Array/AntlrGrammar/ArrayParser.g4 by ANTLR 4.13.2
package Array.AntlrGrammar;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link ArrayParser}.
 */
public interface ArrayParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link ArrayParser#arr}.
	 * @param ctx the parse tree
	 */
	void enterArr(ArrayParser.ArrContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayParser#arr}.
	 * @param ctx the parse tree
	 */
	void exitArr(ArrayParser.ArrContext ctx);
	/**
	 * Enter a parse tree produced by {@link ArrayParser#arrDef}.
	 * @param ctx the parse tree
	 */
	void enterArrDef(ArrayParser.ArrDefContext ctx);
	/**
	 * Exit a parse tree produced by {@link ArrayParser#arrDef}.
	 * @param ctx the parse tree
	 */
	void exitArrDef(ArrayParser.ArrDefContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayInteger}
	 * labeled alternative in {@link ArrayParser#arrBody}.
	 * @param ctx the parse tree
	 */
	void enterArrayInteger(ArrayParser.ArrayIntegerContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayInteger}
	 * labeled alternative in {@link ArrayParser#arrBody}.
	 * @param ctx the parse tree
	 */
	void exitArrayInteger(ArrayParser.ArrayIntegerContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayString}
	 * labeled alternative in {@link ArrayParser#arrBody}.
	 * @param ctx the parse tree
	 */
	void enterArrayString(ArrayParser.ArrayStringContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayString}
	 * labeled alternative in {@link ArrayParser#arrBody}.
	 * @param ctx the parse tree
	 */
	void exitArrayString(ArrayParser.ArrayStringContext ctx);
}