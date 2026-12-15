// Generated from C:/Users/mdala/Desktop/SELabs/AntlrTraining/src/Array/AntlrGrammar/ArrayParser.g4 by ANTLR 4.13.2
package Array.AntlrGrammar;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class ArrayParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		Array=1, OpenBraces=2, Comma=3, CloseBraces=4, ArrINT=5, ArrSTR=6, WS=7, 
		NL=8;
	public static final int
		RULE_arr = 0, RULE_arrDef = 1, RULE_arrBody = 2;
	private static String[] makeRuleNames() {
		return new String[] {
			"arr", "arrDef", "arrBody"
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

	@Override
	public String getGrammarFileName() { return "ArrayParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public ArrayParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(ArrayParser.EOF, 0); }
		public List<ArrDefContext> arrDef() {
			return getRuleContexts(ArrDefContext.class);
		}
		public ArrDefContext arrDef(int i) {
			return getRuleContext(ArrDefContext.class,i);
		}
		public ArrContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ArrayParserListener ) ((ArrayParserListener)listener).enterArr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ArrayParserListener ) ((ArrayParserListener)listener).exitArr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ArrayParserVisitor ) return ((ArrayParserVisitor<? extends T>)visitor).visitArr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrContext arr() throws RecognitionException {
		ArrContext _localctx = new ArrContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_arr);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(7); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(6);
				arrDef();
				}
				}
				setState(9); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( _la==Array );
			setState(11);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrDefContext extends ParserRuleContext {
		public TerminalNode Array() { return getToken(ArrayParser.Array, 0); }
		public TerminalNode OpenBraces() { return getToken(ArrayParser.OpenBraces, 0); }
		public ArrBodyContext arrBody() {
			return getRuleContext(ArrBodyContext.class,0);
		}
		public TerminalNode CloseBraces() { return getToken(ArrayParser.CloseBraces, 0); }
		public ArrDefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrDef; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ArrayParserListener ) ((ArrayParserListener)listener).enterArrDef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ArrayParserListener ) ((ArrayParserListener)listener).exitArrDef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ArrayParserVisitor ) return ((ArrayParserVisitor<? extends T>)visitor).visitArrDef(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrDefContext arrDef() throws RecognitionException {
		ArrDefContext _localctx = new ArrDefContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_arrDef);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(13);
			match(Array);
			setState(14);
			match(OpenBraces);
			setState(15);
			arrBody();
			setState(16);
			match(CloseBraces);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrBodyContext extends ParserRuleContext {
		public ArrBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrBody; }
	 
		public ArrBodyContext() { }
		public void copyFrom(ArrBodyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayIntegerContext extends ArrBodyContext {
		public List<TerminalNode> ArrINT() { return getTokens(ArrayParser.ArrINT); }
		public TerminalNode ArrINT(int i) {
			return getToken(ArrayParser.ArrINT, i);
		}
		public List<TerminalNode> Comma() { return getTokens(ArrayParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(ArrayParser.Comma, i);
		}
		public ArrayIntegerContext(ArrBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ArrayParserListener ) ((ArrayParserListener)listener).enterArrayInteger(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ArrayParserListener ) ((ArrayParserListener)listener).exitArrayInteger(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ArrayParserVisitor ) return ((ArrayParserVisitor<? extends T>)visitor).visitArrayInteger(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayStringContext extends ArrBodyContext {
		public List<TerminalNode> ArrSTR() { return getTokens(ArrayParser.ArrSTR); }
		public TerminalNode ArrSTR(int i) {
			return getToken(ArrayParser.ArrSTR, i);
		}
		public List<TerminalNode> Comma() { return getTokens(ArrayParser.Comma); }
		public TerminalNode Comma(int i) {
			return getToken(ArrayParser.Comma, i);
		}
		public ArrayStringContext(ArrBodyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof ArrayParserListener ) ((ArrayParserListener)listener).enterArrayString(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof ArrayParserListener ) ((ArrayParserListener)listener).exitArrayString(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof ArrayParserVisitor ) return ((ArrayParserVisitor<? extends T>)visitor).visitArrayString(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrBodyContext arrBody() throws RecognitionException {
		ArrBodyContext _localctx = new ArrBodyContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_arrBody);
		int _la;
		try {
			setState(34);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ArrINT:
				_localctx = new ArrayIntegerContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(18);
				match(ArrINT);
				setState(23);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(19);
					match(Comma);
					setState(20);
					match(ArrINT);
					}
					}
					setState(25);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case ArrSTR:
				_localctx = new ArrayStringContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(26);
				match(ArrSTR);
				setState(31);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==Comma) {
					{
					{
					setState(27);
					match(Comma);
					setState(28);
					match(ArrSTR);
					}
					}
					setState(33);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\b%\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0001\u0000\u0004\u0000\b\b\u0000\u000b\u0000\f\u0000"+
		"\t\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0005\u0002\u0016\b\u0002"+
		"\n\u0002\f\u0002\u0019\t\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0005"+
		"\u0002\u001e\b\u0002\n\u0002\f\u0002!\t\u0002\u0003\u0002#\b\u0002\u0001"+
		"\u0002\u0000\u0000\u0003\u0000\u0002\u0004\u0000\u0000%\u0000\u0007\u0001"+
		"\u0000\u0000\u0000\u0002\r\u0001\u0000\u0000\u0000\u0004\"\u0001\u0000"+
		"\u0000\u0000\u0006\b\u0003\u0002\u0001\u0000\u0007\u0006\u0001\u0000\u0000"+
		"\u0000\b\t\u0001\u0000\u0000\u0000\t\u0007\u0001\u0000\u0000\u0000\t\n"+
		"\u0001\u0000\u0000\u0000\n\u000b\u0001\u0000\u0000\u0000\u000b\f\u0005"+
		"\u0000\u0000\u0001\f\u0001\u0001\u0000\u0000\u0000\r\u000e\u0005\u0001"+
		"\u0000\u0000\u000e\u000f\u0005\u0002\u0000\u0000\u000f\u0010\u0003\u0004"+
		"\u0002\u0000\u0010\u0011\u0005\u0004\u0000\u0000\u0011\u0003\u0001\u0000"+
		"\u0000\u0000\u0012\u0017\u0005\u0005\u0000\u0000\u0013\u0014\u0005\u0003"+
		"\u0000\u0000\u0014\u0016\u0005\u0005\u0000\u0000\u0015\u0013\u0001\u0000"+
		"\u0000\u0000\u0016\u0019\u0001\u0000\u0000\u0000\u0017\u0015\u0001\u0000"+
		"\u0000\u0000\u0017\u0018\u0001\u0000\u0000\u0000\u0018#\u0001\u0000\u0000"+
		"\u0000\u0019\u0017\u0001\u0000\u0000\u0000\u001a\u001f\u0005\u0006\u0000"+
		"\u0000\u001b\u001c\u0005\u0003\u0000\u0000\u001c\u001e\u0005\u0006\u0000"+
		"\u0000\u001d\u001b\u0001\u0000\u0000\u0000\u001e!\u0001\u0000\u0000\u0000"+
		"\u001f\u001d\u0001\u0000\u0000\u0000\u001f \u0001\u0000\u0000\u0000 #"+
		"\u0001\u0000\u0000\u0000!\u001f\u0001\u0000\u0000\u0000\"\u0012\u0001"+
		"\u0000\u0000\u0000\"\u001a\u0001\u0000\u0000\u0000#\u0005\u0001\u0000"+
		"\u0000\u0000\u0004\t\u0017\u001f\"";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}