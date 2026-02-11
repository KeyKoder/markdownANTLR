// Generated from C:/Users/victo/Documents/uni/urjc/pl/markdownANTLR/src/FernandezMontano.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.TokenStream;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.misc.*;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class FernandezMontanoLexer extends Lexer {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		H1=1, H2=2, H3=3, H4=4, H5=5, H6=6, HR=7, CODE=8, BLOCKQUOTE=9, START_BOLD=10, 
		START_ITAL=11, PLAINTEXT=12;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"H1", "H2", "H3", "H4", "H5", "H6", "HR", "CODE", "BLOCKQUOTE", "START_BOLD", 
			"START_ITAL", "PLAINTEXT", "CHAR_NOT_NL", "NL"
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
			"START_BOLD", "START_ITAL", "PLAINTEXT"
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


	public FernandezMontanoLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "FernandezMontano.g4"; }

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

	@Override
	public void action(RuleContext _localctx, int ruleIndex, int actionIndex) {
		switch (ruleIndex) {
		case 0:
			H1_action((RuleContext)_localctx, actionIndex);
			break;
		case 1:
			H2_action((RuleContext)_localctx, actionIndex);
			break;
		case 2:
			H3_action((RuleContext)_localctx, actionIndex);
			break;
		case 3:
			H4_action((RuleContext)_localctx, actionIndex);
			break;
		case 4:
			H5_action((RuleContext)_localctx, actionIndex);
			break;
		case 5:
			H6_action((RuleContext)_localctx, actionIndex);
			break;
		case 6:
			HR_action((RuleContext)_localctx, actionIndex);
			break;
		case 7:
			CODE_action((RuleContext)_localctx, actionIndex);
			break;
		case 8:
			BLOCKQUOTE_action((RuleContext)_localctx, actionIndex);
			break;
		case 9:
			START_BOLD_action((RuleContext)_localctx, actionIndex);
			break;
		case 10:
			START_ITAL_action((RuleContext)_localctx, actionIndex);
			break;
		case 11:
			PLAINTEXT_action((RuleContext)_localctx, actionIndex);
			break;
		}
	}
	private void H1_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 0:
			 System.out.print("<h1>" + getText().substring(2) + "</h1>"); 
			break;
		}
	}
	private void H2_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 1:
			 System.out.print("<h2>" + getText().substring(3) + "</h2>"); 
			break;
		}
	}
	private void H3_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 2:
			 System.out.print("<h3>" + getText().substring(4) + "</h3>"); 
			break;
		}
	}
	private void H4_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 3:
			 System.out.print("<h4>" + getText().substring(5) + "</h4>"); 
			break;
		}
	}
	private void H5_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 4:
			 System.out.print("<h5>" + getText().substring(6) + "</h5>"); 
			break;
		}
	}
	private void H6_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 5:
			 System.out.print("<h6>" + getText().substring(7) + "</h6>"); 
			break;
		}
	}
	private void HR_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 6:
			 System.out.println("<hr>"); 
			break;
		}
	}
	private void CODE_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 7:
			 System.out.print("<code><pre>" + getText().substring(3, getText().length()-3) + "</pre></code>"); 
			break;
		}
	}
	private void BLOCKQUOTE_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 8:
			 System.out.print("<blockquote>" + getText().substring(2) + "</blockquote>"); 
			break;
		}
	}
	private void START_BOLD_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 9:
			 System.out.print("<span class=\"bold\">" + getText().substring(2,getText().length()-2) + "</span>"); 
			break;
		}
	}
	private void START_ITAL_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 10:
			 System.out.print("<span class=\"ital\">" + getText().substring(2,getText().length()-2) + "</span>");; 
			break;
		}
	}
	private void PLAINTEXT_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 11:
			 System.out.print(getText()); 
			break;
		}
	}

	public static final String _serializedATN =
		"\u0004\u0000\f\u00cf\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002\u0001"+
		"\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004"+
		"\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007"+
		"\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b"+
		"\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0005\u0000\"\b\u0000\n\u0000\f\u0000%\t\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0005\u0001.\b\u0001\n\u0001\f\u00011\t\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0005\u0002;\b\u0002\n\u0002\f\u0002>\t\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0005\u0003I\b\u0003\n\u0003\f\u0003L\t\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004X\b\u0004\n\u0004"+
		"\f\u0004[\t\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0005\u0005h\b\u0005\n\u0005\f\u0005k\t\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006x\b\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0005\u0007\u0082\b\u0007\n\u0007\f\u0007\u0085\t\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b\u0091\b\b\n\b\f\b\u0094\t\b\u0001"+
		"\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0005\t\u009c\b\t\n\t\f\t\u009f"+
		"\t\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005\t\u00a7\b\t"+
		"\n\t\f\t\u00aa\t\t\u0001\t\u0001\t\u0003\t\u00ae\b\t\u0001\t\u0001\t\u0001"+
		"\n\u0001\n\u0005\n\u00b4\b\n\n\n\f\n\u00b7\t\n\u0001\n\u0001\n\u0001\n"+
		"\u0005\n\u00bc\b\n\n\n\f\n\u00bf\t\n\u0001\n\u0003\n\u00c2\b\n\u0001\n"+
		"\u0001\n\u0001\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\r\u0001"+
		"\r\u0001\r\u0003\r\u00ce\b\r\u0001\u0083\u0000\u000e\u0001\u0001\u0003"+
		"\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f\b\u0011"+
		"\t\u0013\n\u0015\u000b\u0017\f\u0019\u0000\u001b\u0000\u0001\u0000\u0001"+
		"\u0002\u0000\n\n\r\r\u00dd\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0003"+
		"\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000\u0007"+
		"\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b\u0001"+
		"\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001\u0000"+
		"\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001\u0000"+
		"\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001\u0000"+
		"\u0000\u0000\u0001\u001d\u0001\u0000\u0000\u0000\u0003(\u0001\u0000\u0000"+
		"\u0000\u00054\u0001\u0000\u0000\u0000\u0007A\u0001\u0000\u0000\u0000\t"+
		"O\u0001\u0000\u0000\u0000\u000b^\u0001\u0000\u0000\u0000\rw\u0001\u0000"+
		"\u0000\u0000\u000f|\u0001\u0000\u0000\u0000\u0011\u008c\u0001\u0000\u0000"+
		"\u0000\u0013\u00ad\u0001\u0000\u0000\u0000\u0015\u00c1\u0001\u0000\u0000"+
		"\u0000\u0017\u00c5\u0001\u0000\u0000\u0000\u0019\u00c8\u0001\u0000\u0000"+
		"\u0000\u001b\u00cd\u0001\u0000\u0000\u0000\u001d\u001e\u0005#\u0000\u0000"+
		"\u001e\u001f\u0005 \u0000\u0000\u001f#\u0001\u0000\u0000\u0000 \"\u0003"+
		"\u0019\f\u0000! \u0001\u0000\u0000\u0000\"%\u0001\u0000\u0000\u0000#!"+
		"\u0001\u0000\u0000\u0000#$\u0001\u0000\u0000\u0000$&\u0001\u0000\u0000"+
		"\u0000%#\u0001\u0000\u0000\u0000&\'\u0006\u0000\u0000\u0000\'\u0002\u0001"+
		"\u0000\u0000\u0000()\u0005#\u0000\u0000)*\u0005#\u0000\u0000*+\u0005 "+
		"\u0000\u0000+/\u0001\u0000\u0000\u0000,.\u0003\u0019\f\u0000-,\u0001\u0000"+
		"\u0000\u0000.1\u0001\u0000\u0000\u0000/-\u0001\u0000\u0000\u0000/0\u0001"+
		"\u0000\u0000\u000002\u0001\u0000\u0000\u00001/\u0001\u0000\u0000\u0000"+
		"23\u0006\u0001\u0001\u00003\u0004\u0001\u0000\u0000\u000045\u0005#\u0000"+
		"\u000056\u0005#\u0000\u000067\u0005#\u0000\u000078\u0005 \u0000\u0000"+
		"8<\u0001\u0000\u0000\u00009;\u0003\u0019\f\u0000:9\u0001\u0000\u0000\u0000"+
		";>\u0001\u0000\u0000\u0000<:\u0001\u0000\u0000\u0000<=\u0001\u0000\u0000"+
		"\u0000=?\u0001\u0000\u0000\u0000><\u0001\u0000\u0000\u0000?@\u0006\u0002"+
		"\u0002\u0000@\u0006\u0001\u0000\u0000\u0000AB\u0005#\u0000\u0000BC\u0005"+
		"#\u0000\u0000CD\u0005#\u0000\u0000DE\u0005#\u0000\u0000EF\u0005 \u0000"+
		"\u0000FJ\u0001\u0000\u0000\u0000GI\u0003\u0019\f\u0000HG\u0001\u0000\u0000"+
		"\u0000IL\u0001\u0000\u0000\u0000JH\u0001\u0000\u0000\u0000JK\u0001\u0000"+
		"\u0000\u0000KM\u0001\u0000\u0000\u0000LJ\u0001\u0000\u0000\u0000MN\u0006"+
		"\u0003\u0003\u0000N\b\u0001\u0000\u0000\u0000OP\u0005#\u0000\u0000PQ\u0005"+
		"#\u0000\u0000QR\u0005#\u0000\u0000RS\u0005#\u0000\u0000ST\u0005#\u0000"+
		"\u0000TU\u0005 \u0000\u0000UY\u0001\u0000\u0000\u0000VX\u0003\u0019\f"+
		"\u0000WV\u0001\u0000\u0000\u0000X[\u0001\u0000\u0000\u0000YW\u0001\u0000"+
		"\u0000\u0000YZ\u0001\u0000\u0000\u0000Z\\\u0001\u0000\u0000\u0000[Y\u0001"+
		"\u0000\u0000\u0000\\]\u0006\u0004\u0004\u0000]\n\u0001\u0000\u0000\u0000"+
		"^_\u0005#\u0000\u0000_`\u0005#\u0000\u0000`a\u0005#\u0000\u0000ab\u0005"+
		"#\u0000\u0000bc\u0005#\u0000\u0000cd\u0005#\u0000\u0000de\u0005 \u0000"+
		"\u0000ei\u0001\u0000\u0000\u0000fh\u0003\u0019\f\u0000gf\u0001\u0000\u0000"+
		"\u0000hk\u0001\u0000\u0000\u0000ig\u0001\u0000\u0000\u0000ij\u0001\u0000"+
		"\u0000\u0000jl\u0001\u0000\u0000\u0000ki\u0001\u0000\u0000\u0000lm\u0006"+
		"\u0005\u0005\u0000m\f\u0001\u0000\u0000\u0000no\u0005*\u0000\u0000op\u0005"+
		"*\u0000\u0000px\u0005*\u0000\u0000qr\u0005-\u0000\u0000rs\u0005-\u0000"+
		"\u0000sx\u0005-\u0000\u0000tu\u0005_\u0000\u0000uv\u0005_\u0000\u0000"+
		"vx\u0005_\u0000\u0000wn\u0001\u0000\u0000\u0000wq\u0001\u0000\u0000\u0000"+
		"wt\u0001\u0000\u0000\u0000xy\u0001\u0000\u0000\u0000yz\u0003\u001b\r\u0000"+
		"z{\u0006\u0006\u0006\u0000{\u000e\u0001\u0000\u0000\u0000|}\u0005~\u0000"+
		"\u0000}~\u0005~\u0000\u0000~\u007f\u0005~\u0000\u0000\u007f\u0083\u0001"+
		"\u0000\u0000\u0000\u0080\u0082\t\u0000\u0000\u0000\u0081\u0080\u0001\u0000"+
		"\u0000\u0000\u0082\u0085\u0001\u0000\u0000\u0000\u0083\u0084\u0001\u0000"+
		"\u0000\u0000\u0083\u0081\u0001\u0000\u0000\u0000\u0084\u0086\u0001\u0000"+
		"\u0000\u0000\u0085\u0083\u0001\u0000\u0000\u0000\u0086\u0087\u0005~\u0000"+
		"\u0000\u0087\u0088\u0005~\u0000\u0000\u0088\u0089\u0005~\u0000\u0000\u0089"+
		"\u008a\u0001\u0000\u0000\u0000\u008a\u008b\u0006\u0007\u0007\u0000\u008b"+
		"\u0010\u0001\u0000\u0000\u0000\u008c\u008d\u0005>\u0000\u0000\u008d\u008e"+
		"\u0005 \u0000\u0000\u008e\u0092\u0001\u0000\u0000\u0000\u008f\u0091\u0003"+
		"\u0019\f\u0000\u0090\u008f\u0001\u0000\u0000\u0000\u0091\u0094\u0001\u0000"+
		"\u0000\u0000\u0092\u0090\u0001\u0000\u0000\u0000\u0092\u0093\u0001\u0000"+
		"\u0000\u0000\u0093\u0095\u0001\u0000\u0000\u0000\u0094\u0092\u0001\u0000"+
		"\u0000\u0000\u0095\u0096\u0006\b\b\u0000\u0096\u0012\u0001\u0000\u0000"+
		"\u0000\u0097\u0098\u0005*\u0000\u0000\u0098\u0099\u0005*\u0000\u0000\u0099"+
		"\u009d\u0001\u0000\u0000\u0000\u009a\u009c\u0003\u0019\f\u0000\u009b\u009a"+
		"\u0001\u0000\u0000\u0000\u009c\u009f\u0001\u0000\u0000\u0000\u009d\u009b"+
		"\u0001\u0000\u0000\u0000\u009d\u009e\u0001\u0000\u0000\u0000\u009e\u00a0"+
		"\u0001\u0000\u0000\u0000\u009f\u009d\u0001\u0000\u0000\u0000\u00a0\u00a1"+
		"\u0005*\u0000\u0000\u00a1\u00ae\u0005*\u0000\u0000\u00a2\u00a3\u0005_"+
		"\u0000\u0000\u00a3\u00a4\u0005_\u0000\u0000\u00a4\u00a8\u0001\u0000\u0000"+
		"\u0000\u00a5\u00a7\u0003\u0019\f\u0000\u00a6\u00a5\u0001\u0000\u0000\u0000"+
		"\u00a7\u00aa\u0001\u0000\u0000\u0000\u00a8\u00a6\u0001\u0000\u0000\u0000"+
		"\u00a8\u00a9\u0001\u0000\u0000\u0000\u00a9\u00ab\u0001\u0000\u0000\u0000"+
		"\u00aa\u00a8\u0001\u0000\u0000\u0000\u00ab\u00ac\u0005_\u0000\u0000\u00ac"+
		"\u00ae\u0005_\u0000\u0000\u00ad\u0097\u0001\u0000\u0000\u0000\u00ad\u00a2"+
		"\u0001\u0000\u0000\u0000\u00ae\u00af\u0001\u0000\u0000\u0000\u00af\u00b0"+
		"\u0006\t\t\u0000\u00b0\u0014\u0001\u0000\u0000\u0000\u00b1\u00b5\u0005"+
		"*\u0000\u0000\u00b2\u00b4\u0003\u0019\f\u0000\u00b3\u00b2\u0001\u0000"+
		"\u0000\u0000\u00b4\u00b7\u0001\u0000\u0000\u0000\u00b5\u00b3\u0001\u0000"+
		"\u0000\u0000\u00b5\u00b6\u0001\u0000\u0000\u0000\u00b6\u00b8\u0001\u0000"+
		"\u0000\u0000\u00b7\u00b5\u0001\u0000\u0000\u0000\u00b8\u00c2\u0005*\u0000"+
		"\u0000\u00b9\u00bd\u0005_\u0000\u0000\u00ba\u00bc\u0003\u0019\f\u0000"+
		"\u00bb\u00ba\u0001\u0000\u0000\u0000\u00bc\u00bf\u0001\u0000\u0000\u0000"+
		"\u00bd\u00bb\u0001\u0000\u0000\u0000\u00bd\u00be\u0001\u0000\u0000\u0000"+
		"\u00be\u00c0\u0001\u0000\u0000\u0000\u00bf\u00bd\u0001\u0000\u0000\u0000"+
		"\u00c0\u00c2\u0005_\u0000\u0000\u00c1\u00b1\u0001\u0000\u0000\u0000\u00c1"+
		"\u00b9\u0001\u0000\u0000\u0000\u00c2\u00c3\u0001\u0000\u0000\u0000\u00c3"+
		"\u00c4\u0006\n\n\u0000\u00c4\u0016\u0001\u0000\u0000\u0000\u00c5\u00c6"+
		"\t\u0000\u0000\u0000\u00c6\u00c7\u0006\u000b\u000b\u0000\u00c7\u0018\u0001"+
		"\u0000\u0000\u0000\u00c8\u00c9\b\u0000\u0000\u0000\u00c9\u001a\u0001\u0000"+
		"\u0000\u0000\u00ca\u00ce\u0005\n\u0000\u0000\u00cb\u00cc\u0005\r\u0000"+
		"\u0000\u00cc\u00ce\u0005\n\u0000\u0000\u00cd\u00ca\u0001\u0000\u0000\u0000"+
		"\u00cd\u00cb\u0001\u0000\u0000\u0000\u00ce\u001c\u0001\u0000\u0000\u0000"+
		"\u0011\u0000#/<JYiw\u0083\u0092\u009d\u00a8\u00ad\u00b5\u00bd\u00c1\u00cd"+
		"\f\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0002\u0002\u0001\u0003\u0003"+
		"\u0001\u0004\u0004\u0001\u0005\u0005\u0001\u0006\u0006\u0001\u0007\u0007"+
		"\u0001\b\b\u0001\t\t\u0001\n\n\u0001\u000b\u000b";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}