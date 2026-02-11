// Generated from C:/Users/victo/Documents/uni/urjc/pl/markdownANTLR/src/FernandezMontano.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class FernandezMontanoParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		H1=1, H2=2, H3=3, H4=4, H5=5, H6=6, HR=7, CODE=8, BLOCKQUOTE=9, START_BOLD=10, 
		START_ITAL=11, PLAINTEXT=12, OTHER_BOLD=13, END_BOLD=14, OTHER_ITAL=15, 
		END_ITAL=16;
	public static final int
		RULE_r = 0;
	private static String[] makeRuleNames() {
		return new String[] {
			"r"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "H1", "H2", "H3", "H4", "H5", "H6", "HR", "CODE", "BLOCKQUOTE", 
			"START_BOLD", "START_ITAL", "PLAINTEXT", "OTHER_BOLD", "END_BOLD", "OTHER_ITAL", 
			"END_ITAL"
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
	public String getGrammarFileName() { return "FernandezMontano.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public FernandezMontanoParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RContext extends ParserRuleContext {
		public List<TerminalNode> H1() { return getTokens(FernandezMontanoParser.H1); }
		public TerminalNode H1(int i) {
			return getToken(FernandezMontanoParser.H1, i);
		}
		public List<TerminalNode> H2() { return getTokens(FernandezMontanoParser.H2); }
		public TerminalNode H2(int i) {
			return getToken(FernandezMontanoParser.H2, i);
		}
		public List<TerminalNode> H3() { return getTokens(FernandezMontanoParser.H3); }
		public TerminalNode H3(int i) {
			return getToken(FernandezMontanoParser.H3, i);
		}
		public List<TerminalNode> H4() { return getTokens(FernandezMontanoParser.H4); }
		public TerminalNode H4(int i) {
			return getToken(FernandezMontanoParser.H4, i);
		}
		public List<TerminalNode> H5() { return getTokens(FernandezMontanoParser.H5); }
		public TerminalNode H5(int i) {
			return getToken(FernandezMontanoParser.H5, i);
		}
		public List<TerminalNode> H6() { return getTokens(FernandezMontanoParser.H6); }
		public TerminalNode H6(int i) {
			return getToken(FernandezMontanoParser.H6, i);
		}
		public List<TerminalNode> HR() { return getTokens(FernandezMontanoParser.HR); }
		public TerminalNode HR(int i) {
			return getToken(FernandezMontanoParser.HR, i);
		}
		public List<TerminalNode> START_BOLD() { return getTokens(FernandezMontanoParser.START_BOLD); }
		public TerminalNode START_BOLD(int i) {
			return getToken(FernandezMontanoParser.START_BOLD, i);
		}
		public List<TerminalNode> OTHER_BOLD() { return getTokens(FernandezMontanoParser.OTHER_BOLD); }
		public TerminalNode OTHER_BOLD(int i) {
			return getToken(FernandezMontanoParser.OTHER_BOLD, i);
		}
		public List<TerminalNode> END_BOLD() { return getTokens(FernandezMontanoParser.END_BOLD); }
		public TerminalNode END_BOLD(int i) {
			return getToken(FernandezMontanoParser.END_BOLD, i);
		}
		public List<TerminalNode> START_ITAL() { return getTokens(FernandezMontanoParser.START_ITAL); }
		public TerminalNode START_ITAL(int i) {
			return getToken(FernandezMontanoParser.START_ITAL, i);
		}
		public List<TerminalNode> OTHER_ITAL() { return getTokens(FernandezMontanoParser.OTHER_ITAL); }
		public TerminalNode OTHER_ITAL(int i) {
			return getToken(FernandezMontanoParser.OTHER_ITAL, i);
		}
		public List<TerminalNode> END_ITAL() { return getTokens(FernandezMontanoParser.END_ITAL); }
		public TerminalNode END_ITAL(int i) {
			return getToken(FernandezMontanoParser.END_ITAL, i);
		}
		public List<TerminalNode> BLOCKQUOTE() { return getTokens(FernandezMontanoParser.BLOCKQUOTE); }
		public TerminalNode BLOCKQUOTE(int i) {
			return getToken(FernandezMontanoParser.BLOCKQUOTE, i);
		}
		public List<TerminalNode> CODE() { return getTokens(FernandezMontanoParser.CODE); }
		public TerminalNode CODE(int i) {
			return getToken(FernandezMontanoParser.CODE, i);
		}
		public List<TerminalNode> PLAINTEXT() { return getTokens(FernandezMontanoParser.PLAINTEXT); }
		public TerminalNode PLAINTEXT(int i) {
			return getToken(FernandezMontanoParser.PLAINTEXT, i);
		}
		public RContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_r; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof FernandezMontanoListener ) ((FernandezMontanoListener)listener).enterR(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FernandezMontanoListener ) ((FernandezMontanoListener)listener).exitR(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FernandezMontanoVisitor ) return ((FernandezMontanoVisitor<? extends T>)visitor).visitR(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RContext r() throws RecognitionException {
		RContext _localctx = new RContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_r);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(5);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 131070L) != 0)) {
				{
				{
				setState(2);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 131070L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(7);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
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
		"\u0004\u0001\u0010\t\u0002\u0000\u0007\u0000\u0001\u0000\u0005\u0000\u0004"+
		"\b\u0000\n\u0000\f\u0000\u0007\t\u0000\u0001\u0000\u0000\u0000\u0001\u0000"+
		"\u0000\u0001\u0001\u0000\u0001\u0010\b\u0000\u0005\u0001\u0000\u0000\u0000"+
		"\u0002\u0004\u0007\u0000\u0000\u0000\u0003\u0002\u0001\u0000\u0000\u0000"+
		"\u0004\u0007\u0001\u0000\u0000\u0000\u0005\u0003\u0001\u0000\u0000\u0000"+
		"\u0005\u0006\u0001\u0000\u0000\u0000\u0006\u0001\u0001\u0000\u0000\u0000"+
		"\u0007\u0005\u0001\u0000\u0000\u0000\u0001\u0005";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}