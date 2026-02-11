// Generated from C:/Users/victo/Documents/uni/urjc/pl/markdownANTLR/src/FernandezMontanoParser.g4 by ANTLR 4.13.2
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
		START_ITAL=11, HYPERLINK_START=12, HYPERLINK_END=13, HYPERLINK_END_INVALID=14, 
		HYPERLINK=15, HYPERLINK_INVALID=16, UL=17, PLAINTEXT=18, LI=19, LI_TEXT=20, 
		LI_END=21, UL_END=22;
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
			null, null, null, null, null, null, null, null, null, null, null, null, 
			null, null, null, null, null, null, null, "'- '"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "H1", "H2", "H3", "H4", "H5", "H6", "HR", "CODE", "BLOCKQUOTE", 
			"START_BOLD", "START_ITAL", "HYPERLINK_START", "HYPERLINK_END", "HYPERLINK_END_INVALID", 
			"HYPERLINK", "HYPERLINK_INVALID", "UL", "PLAINTEXT", "LI", "LI_TEXT", 
			"LI_END", "UL_END"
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
	public String getGrammarFileName() { return "FernandezMontanoParser.g4"; }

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
		public List<TerminalNode> START_ITAL() { return getTokens(FernandezMontanoParser.START_ITAL); }
		public TerminalNode START_ITAL(int i) {
			return getToken(FernandezMontanoParser.START_ITAL, i);
		}
		public List<TerminalNode> BLOCKQUOTE() { return getTokens(FernandezMontanoParser.BLOCKQUOTE); }
		public TerminalNode BLOCKQUOTE(int i) {
			return getToken(FernandezMontanoParser.BLOCKQUOTE, i);
		}
		public List<TerminalNode> CODE() { return getTokens(FernandezMontanoParser.CODE); }
		public TerminalNode CODE(int i) {
			return getToken(FernandezMontanoParser.CODE, i);
		}
		public List<TerminalNode> HYPERLINK() { return getTokens(FernandezMontanoParser.HYPERLINK); }
		public TerminalNode HYPERLINK(int i) {
			return getToken(FernandezMontanoParser.HYPERLINK, i);
		}
		public List<TerminalNode> HYPERLINK_INVALID() { return getTokens(FernandezMontanoParser.HYPERLINK_INVALID); }
		public TerminalNode HYPERLINK_INVALID(int i) {
			return getToken(FernandezMontanoParser.HYPERLINK_INVALID, i);
		}
		public List<TerminalNode> UL() { return getTokens(FernandezMontanoParser.UL); }
		public TerminalNode UL(int i) {
			return getToken(FernandezMontanoParser.UL, i);
		}
		public List<TerminalNode> LI() { return getTokens(FernandezMontanoParser.LI); }
		public TerminalNode LI(int i) {
			return getToken(FernandezMontanoParser.LI, i);
		}
		public List<TerminalNode> LI_TEXT() { return getTokens(FernandezMontanoParser.LI_TEXT); }
		public TerminalNode LI_TEXT(int i) {
			return getToken(FernandezMontanoParser.LI_TEXT, i);
		}
		public List<TerminalNode> LI_END() { return getTokens(FernandezMontanoParser.LI_END); }
		public TerminalNode LI_END(int i) {
			return getToken(FernandezMontanoParser.LI_END, i);
		}
		public List<TerminalNode> UL_END() { return getTokens(FernandezMontanoParser.UL_END); }
		public TerminalNode UL_END(int i) {
			return getToken(FernandezMontanoParser.UL_END, i);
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
			if ( listener instanceof FernandezMontanoParserListener ) ((FernandezMontanoParserListener)listener).enterR(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof FernandezMontanoParserListener ) ((FernandezMontanoParserListener)listener).exitR(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof FernandezMontanoParserVisitor ) return ((FernandezMontanoParserVisitor<? extends T>)visitor).visitR(this);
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
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 8359934L) != 0)) {
				{
				{
				setState(2);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 8359934L) != 0)) ) {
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
		"\u0004\u0001\u0016\t\u0002\u0000\u0007\u0000\u0001\u0000\u0005\u0000\u0004"+
		"\b\u0000\n\u0000\f\u0000\u0007\t\u0000\u0001\u0000\u0000\u0000\u0001\u0000"+
		"\u0000\u0001\u0002\u0000\u0001\u000b\u000f\u0016\b\u0000\u0005\u0001\u0000"+
		"\u0000\u0000\u0002\u0004\u0007\u0000\u0000\u0000\u0003\u0002\u0001\u0000"+
		"\u0000\u0000\u0004\u0007\u0001\u0000\u0000\u0000\u0005\u0003\u0001\u0000"+
		"\u0000\u0000\u0005\u0006\u0001\u0000\u0000\u0000\u0006\u0001\u0001\u0000"+
		"\u0000\u0000\u0007\u0005\u0001\u0000\u0000\u0000\u0001\u0005";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}