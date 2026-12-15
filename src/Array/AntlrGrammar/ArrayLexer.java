// Generated from C:/Users/mdala/Desktop/SELabs/AntlrTraining/src/Array/AntlrGrammar/ArrayLexer.g4 by ANTLR 4.13.2
package Array.AntlrGrammar;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class ArrayLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		Array=1, OpenBraces=2, Comma=3, CloseBraces=4, ArrINT=5, ArrSTR=6, WS=7, 
		NL=8;
	public static final int
		ArrayMode=1;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE", "ArrayMode"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"Array", "OpenBraces", "Comma", "CloseBraces", "ArrINT", "ArrSTR", "WS", 
			"NL", "NUM", "String"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'arr'", "'['", "','", "']'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "Array", "OpenBraces", "Comma", "CloseBraces", "ArrINT", "ArrSTR", 
			"WS", "NL"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}


	public ArrayLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "ArrayLexer.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public String[] getChannelNames() { return channelNames; }

	@Override
	public String[] getModeNames() { return modeNames; }

	@Override
	public ATN getATN() { return _ATN; }

	public static final String _serializedATN =
		"\u0004\u0000\b@\u0006\uffff\uffff\u0006\uffff\uffff\u0002\u0000\u0007"+
		"\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007"+
		"\u0003\u0002\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007"+
		"\u0006\u0002\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0004\u0004\u0004&\b\u0004\u000b\u0004\f\u0004\'\u0001"+
		"\u0005\u0004\u0005+\b\u0005\u000b\u0005\f\u0005,\u0001\u0006\u0004\u0006"+
		"0\b\u0006\u000b\u0006\f\u00061\u0001\u0006\u0001\u0006\u0001\u0007\u0004"+
		"\u00077\b\u0007\u000b\u0007\f\u00078\u0001\u0007\u0001\u0007\u0001\b\u0001"+
		"\b\u0001\t\u0001\t\u0000\u0000\n\u0002\u0001\u0004\u0002\u0006\u0003\b"+
		"\u0004\n\u0005\f\u0006\u000e\u0007\u0010\b\u0012\u0000\u0014\u0000\u0002"+
		"\u0000\u0001\u0004\u0002\u0000\t\t  \u0002\u0000\n\n\r\r\u0001\u00000"+
		"9\u0002\u0000AZaz@\u0000\u0002\u0001\u0000\u0000\u0000\u0000\u0004\u0001"+
		"\u0000\u0000\u0000\u0001\u0006\u0001\u0000\u0000\u0000\u0001\b\u0001\u0000"+
		"\u0000\u0000\u0001\n\u0001\u0000\u0000\u0000\u0001\f\u0001\u0000\u0000"+
		"\u0000\u0001\u000e\u0001\u0000\u0000\u0000\u0001\u0010\u0001\u0000\u0000"+
		"\u0000\u0002\u0016\u0001\u0000\u0000\u0000\u0004\u001a\u0001\u0000\u0000"+
		"\u0000\u0006\u001e\u0001\u0000\u0000\u0000\b \u0001\u0000\u0000\u0000"+
		"\n%\u0001\u0000\u0000\u0000\f*\u0001\u0000\u0000\u0000\u000e/\u0001\u0000"+
		"\u0000\u0000\u00106\u0001\u0000\u0000\u0000\u0012<\u0001\u0000\u0000\u0000"+
		"\u0014>\u0001\u0000\u0000\u0000\u0016\u0017\u0005a\u0000\u0000\u0017\u0018"+
		"\u0005r\u0000\u0000\u0018\u0019\u0005r\u0000\u0000\u0019\u0003\u0001\u0000"+
		"\u0000\u0000\u001a\u001b\u0005[\u0000\u0000\u001b\u001c\u0001\u0000\u0000"+
		"\u0000\u001c\u001d\u0006\u0001\u0000\u0000\u001d\u0005\u0001\u0000\u0000"+
		"\u0000\u001e\u001f\u0005,\u0000\u0000\u001f\u0007\u0001\u0000\u0000\u0000"+
		" !\u0005]\u0000\u0000!\"\u0001\u0000\u0000\u0000\"#\u0006\u0003\u0001"+
		"\u0000#\t\u0001\u0000\u0000\u0000$&\u0003\u0012\b\u0000%$\u0001\u0000"+
		"\u0000\u0000&\'\u0001\u0000\u0000\u0000\'%\u0001\u0000\u0000\u0000\'("+
		"\u0001\u0000\u0000\u0000(\u000b\u0001\u0000\u0000\u0000)+\u0003\u0014"+
		"\t\u0000*)\u0001\u0000\u0000\u0000+,\u0001\u0000\u0000\u0000,*\u0001\u0000"+
		"\u0000\u0000,-\u0001\u0000\u0000\u0000-\r\u0001\u0000\u0000\u0000.0\u0007"+
		"\u0000\u0000\u0000/.\u0001\u0000\u0000\u000001\u0001\u0000\u0000\u0000"+
		"1/\u0001\u0000\u0000\u000012\u0001\u0000\u0000\u000023\u0001\u0000\u0000"+
		"\u000034\u0006\u0006\u0002\u00004\u000f\u0001\u0000\u0000\u000057\u0007"+
		"\u0001\u0000\u000065\u0001\u0000\u0000\u000078\u0001\u0000\u0000\u0000"+
		"86\u0001\u0000\u0000\u000089\u0001\u0000\u0000\u00009:\u0001\u0000\u0000"+
		"\u0000:;\u0006\u0007\u0002\u0000;\u0011\u0001\u0000\u0000\u0000<=\u0007"+
		"\u0002\u0000\u0000=\u0013\u0001\u0000\u0000\u0000>?\u0007\u0003\u0000"+
		"\u0000?\u0015\u0001\u0000\u0000\u0000\u0006\u0000\u0001\',18\u0003\u0005"+
		"\u0001\u0000\u0004\u0000\u0000\u0006\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}