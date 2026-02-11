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
		START_ITAL=11, HYPERLINK_START=12, HYPERLINK_END=13, HYPERLINK_END_INVALID=14, 
		HYPERLINK=15, HYPERLINK_INVALID=16, PLAINTEXT=17;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"H1", "H2", "H3", "H4", "H5", "H6", "HR", "CODE", "BLOCKQUOTE", "START_BOLD", 
			"START_ITAL", "HYPERLINK_START", "HYPERLINK_END", "HYPERLINK_END_INVALID", 
			"HYPERLINK", "HYPERLINK_INVALID", "PLAINTEXT", "URL_VALID_CHARS", "CHAR_NOT_NL", 
			"NL"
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
			"START_BOLD", "START_ITAL", "HYPERLINK_START", "HYPERLINK_END", "HYPERLINK_END_INVALID", 
			"HYPERLINK", "HYPERLINK_INVALID", "PLAINTEXT"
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
		case 14:
			HYPERLINK_action((RuleContext)_localctx, actionIndex);
			break;
		case 15:
			HYPERLINK_INVALID_action((RuleContext)_localctx, actionIndex);
			break;
		case 16:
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
			 System.out.print("<span class=\"ital\">" + getText().substring(2,getText().length()-2) + "</span>"); 
			break;
		}
	}
	private void HYPERLINK_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 11:
			 System.out.print("<a href=\"" + getText().substring(getText().lastIndexOf("(")+1, getText().length()-1) + "\">" + getText().substring(1, getText().lastIndexOf("(")-1) + "</a>"); 
			break;
		}
	}
	private void HYPERLINK_INVALID_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 12:
			 System.out.print("<a href=\"" + getText().substring(getText().lastIndexOf("(")+1, getText().length()-1) + "\">" + getText().substring(1, getText().lastIndexOf("(")-1) + "(URL enlace aparentemente incorrecta)</a>"); 
			break;
		}
	}
	private void PLAINTEXT_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 13:
			 System.out.print(getText()); 
			break;
		}
	}

	public static final String _serializedATN =
		"\u0004\u0000\u0011\u010c\u0006\uffff\uffff\u0002\u0000\u0007\u0000\u0002"+
		"\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002"+
		"\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002"+
		"\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002"+
		"\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e"+
		"\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011"+
		"\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0001\u0000\u0001\u0000"+
		"\u0001\u0000\u0001\u0000\u0005\u0000.\b\u0000\n\u0000\f\u00001\t\u0000"+
		"\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0005\u0001:\b\u0001\n\u0001\f\u0001=\t\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0005\u0002G\b\u0002\n\u0002\f\u0002J\t\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0005\u0003U\b\u0003\n\u0003\f\u0003X\t\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004d\b\u0004"+
		"\n\u0004\f\u0004g\t\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0005\u0005t\b\u0005\n\u0005\f\u0005w\t\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u0084\b\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0005\u0007\u008e\b\u0007\n\u0007\f\u0007\u0091"+
		"\t\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b\u009d\b\b\n\b\f\b\u00a0"+
		"\t\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0005\t\u00a8\b\t"+
		"\n\t\f\t\u00ab\t\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005"+
		"\t\u00b3\b\t\n\t\f\t\u00b6\t\t\u0001\t\u0001\t\u0003\t\u00ba\b\t\u0001"+
		"\t\u0001\t\u0001\n\u0001\n\u0005\n\u00c0\b\n\n\n\f\n\u00c3\t\n\u0001\n"+
		"\u0001\n\u0001\n\u0005\n\u00c8\b\n\n\n\f\n\u00cb\t\n\u0001\n\u0003\n\u00ce"+
		"\b\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0005\u000b\u00d4\b\u000b"+
		"\n\u000b\f\u000b\u00d7\t\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u00e2\b\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0005\f\u00e9\b\f\n\f\f\f\u00ec\t\f\u0001\f"+
		"\u0001\f\u0001\r\u0001\r\u0005\r\u00f2\b\r\n\r\f\r\u00f5\t\r\u0001\r\u0001"+
		"\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0011"+
		"\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0003\u0013\u010b\b\u0013\u0002\u008f\u00f3\u0000\u0014\u0001\u0001\u0003"+
		"\u0002\u0005\u0003\u0007\u0004\t\u0005\u000b\u0006\r\u0007\u000f\b\u0011"+
		"\t\u0013\n\u0015\u000b\u0017\f\u0019\r\u001b\u000e\u001d\u000f\u001f\u0010"+
		"!\u0011#\u0000%\u0000\'\u0000\u0001\u0000\u0002\u0006\u0000%&-:??AZ__"+
		"az\u0002\u0000\n\n\r\r\u011d\u0000\u0001\u0001\u0000\u0000\u0000\u0000"+
		"\u0003\u0001\u0000\u0000\u0000\u0000\u0005\u0001\u0000\u0000\u0000\u0000"+
		"\u0007\u0001\u0000\u0000\u0000\u0000\t\u0001\u0000\u0000\u0000\u0000\u000b"+
		"\u0001\u0000\u0000\u0000\u0000\r\u0001\u0000\u0000\u0000\u0000\u000f\u0001"+
		"\u0000\u0000\u0000\u0000\u0011\u0001\u0000\u0000\u0000\u0000\u0013\u0001"+
		"\u0000\u0000\u0000\u0000\u0015\u0001\u0000\u0000\u0000\u0000\u0017\u0001"+
		"\u0000\u0000\u0000\u0000\u0019\u0001\u0000\u0000\u0000\u0000\u001b\u0001"+
		"\u0000\u0000\u0000\u0000\u001d\u0001\u0000\u0000\u0000\u0000\u001f\u0001"+
		"\u0000\u0000\u0000\u0000!\u0001\u0000\u0000\u0000\u0001)\u0001\u0000\u0000"+
		"\u0000\u00034\u0001\u0000\u0000\u0000\u0005@\u0001\u0000\u0000\u0000\u0007"+
		"M\u0001\u0000\u0000\u0000\t[\u0001\u0000\u0000\u0000\u000bj\u0001\u0000"+
		"\u0000\u0000\r\u0083\u0001\u0000\u0000\u0000\u000f\u0088\u0001\u0000\u0000"+
		"\u0000\u0011\u0098\u0001\u0000\u0000\u0000\u0013\u00b9\u0001\u0000\u0000"+
		"\u0000\u0015\u00cd\u0001\u0000\u0000\u0000\u0017\u00d1\u0001\u0000\u0000"+
		"\u0000\u0019\u00da\u0001\u0000\u0000\u0000\u001b\u00ef\u0001\u0000\u0000"+
		"\u0000\u001d\u00f8\u0001\u0000\u0000\u0000\u001f\u00fc\u0001\u0000\u0000"+
		"\u0000!\u0100\u0001\u0000\u0000\u0000#\u0103\u0001\u0000\u0000\u0000%"+
		"\u0105\u0001\u0000\u0000\u0000\'\u010a\u0001\u0000\u0000\u0000)*\u0005"+
		"#\u0000\u0000*+\u0005 \u0000\u0000+/\u0001\u0000\u0000\u0000,.\u0003%"+
		"\u0012\u0000-,\u0001\u0000\u0000\u0000.1\u0001\u0000\u0000\u0000/-\u0001"+
		"\u0000\u0000\u0000/0\u0001\u0000\u0000\u000002\u0001\u0000\u0000\u0000"+
		"1/\u0001\u0000\u0000\u000023\u0006\u0000\u0000\u00003\u0002\u0001\u0000"+
		"\u0000\u000045\u0005#\u0000\u000056\u0005#\u0000\u000067\u0005 \u0000"+
		"\u00007;\u0001\u0000\u0000\u00008:\u0003%\u0012\u000098\u0001\u0000\u0000"+
		"\u0000:=\u0001\u0000\u0000\u0000;9\u0001\u0000\u0000\u0000;<\u0001\u0000"+
		"\u0000\u0000<>\u0001\u0000\u0000\u0000=;\u0001\u0000\u0000\u0000>?\u0006"+
		"\u0001\u0001\u0000?\u0004\u0001\u0000\u0000\u0000@A\u0005#\u0000\u0000"+
		"AB\u0005#\u0000\u0000BC\u0005#\u0000\u0000CD\u0005 \u0000\u0000DH\u0001"+
		"\u0000\u0000\u0000EG\u0003%\u0012\u0000FE\u0001\u0000\u0000\u0000GJ\u0001"+
		"\u0000\u0000\u0000HF\u0001\u0000\u0000\u0000HI\u0001\u0000\u0000\u0000"+
		"IK\u0001\u0000\u0000\u0000JH\u0001\u0000\u0000\u0000KL\u0006\u0002\u0002"+
		"\u0000L\u0006\u0001\u0000\u0000\u0000MN\u0005#\u0000\u0000NO\u0005#\u0000"+
		"\u0000OP\u0005#\u0000\u0000PQ\u0005#\u0000\u0000QR\u0005 \u0000\u0000"+
		"RV\u0001\u0000\u0000\u0000SU\u0003%\u0012\u0000TS\u0001\u0000\u0000\u0000"+
		"UX\u0001\u0000\u0000\u0000VT\u0001\u0000\u0000\u0000VW\u0001\u0000\u0000"+
		"\u0000WY\u0001\u0000\u0000\u0000XV\u0001\u0000\u0000\u0000YZ\u0006\u0003"+
		"\u0003\u0000Z\b\u0001\u0000\u0000\u0000[\\\u0005#\u0000\u0000\\]\u0005"+
		"#\u0000\u0000]^\u0005#\u0000\u0000^_\u0005#\u0000\u0000_`\u0005#\u0000"+
		"\u0000`a\u0005 \u0000\u0000ae\u0001\u0000\u0000\u0000bd\u0003%\u0012\u0000"+
		"cb\u0001\u0000\u0000\u0000dg\u0001\u0000\u0000\u0000ec\u0001\u0000\u0000"+
		"\u0000ef\u0001\u0000\u0000\u0000fh\u0001\u0000\u0000\u0000ge\u0001\u0000"+
		"\u0000\u0000hi\u0006\u0004\u0004\u0000i\n\u0001\u0000\u0000\u0000jk\u0005"+
		"#\u0000\u0000kl\u0005#\u0000\u0000lm\u0005#\u0000\u0000mn\u0005#\u0000"+
		"\u0000no\u0005#\u0000\u0000op\u0005#\u0000\u0000pq\u0005 \u0000\u0000"+
		"qu\u0001\u0000\u0000\u0000rt\u0003%\u0012\u0000sr\u0001\u0000\u0000\u0000"+
		"tw\u0001\u0000\u0000\u0000us\u0001\u0000\u0000\u0000uv\u0001\u0000\u0000"+
		"\u0000vx\u0001\u0000\u0000\u0000wu\u0001\u0000\u0000\u0000xy\u0006\u0005"+
		"\u0005\u0000y\f\u0001\u0000\u0000\u0000z{\u0005*\u0000\u0000{|\u0005*"+
		"\u0000\u0000|\u0084\u0005*\u0000\u0000}~\u0005-\u0000\u0000~\u007f\u0005"+
		"-\u0000\u0000\u007f\u0084\u0005-\u0000\u0000\u0080\u0081\u0005_\u0000"+
		"\u0000\u0081\u0082\u0005_\u0000\u0000\u0082\u0084\u0005_\u0000\u0000\u0083"+
		"z\u0001\u0000\u0000\u0000\u0083}\u0001\u0000\u0000\u0000\u0083\u0080\u0001"+
		"\u0000\u0000\u0000\u0084\u0085\u0001\u0000\u0000\u0000\u0085\u0086\u0003"+
		"\'\u0013\u0000\u0086\u0087\u0006\u0006\u0006\u0000\u0087\u000e\u0001\u0000"+
		"\u0000\u0000\u0088\u0089\u0005~\u0000\u0000\u0089\u008a\u0005~\u0000\u0000"+
		"\u008a\u008b\u0005~\u0000\u0000\u008b\u008f\u0001\u0000\u0000\u0000\u008c"+
		"\u008e\t\u0000\u0000\u0000\u008d\u008c\u0001\u0000\u0000\u0000\u008e\u0091"+
		"\u0001\u0000\u0000\u0000\u008f\u0090\u0001\u0000\u0000\u0000\u008f\u008d"+
		"\u0001\u0000\u0000\u0000\u0090\u0092\u0001\u0000\u0000\u0000\u0091\u008f"+
		"\u0001\u0000\u0000\u0000\u0092\u0093\u0005~\u0000\u0000\u0093\u0094\u0005"+
		"~\u0000\u0000\u0094\u0095\u0005~\u0000\u0000\u0095\u0096\u0001\u0000\u0000"+
		"\u0000\u0096\u0097\u0006\u0007\u0007\u0000\u0097\u0010\u0001\u0000\u0000"+
		"\u0000\u0098\u0099\u0005>\u0000\u0000\u0099\u009a\u0005 \u0000\u0000\u009a"+
		"\u009e\u0001\u0000\u0000\u0000\u009b\u009d\u0003%\u0012\u0000\u009c\u009b"+
		"\u0001\u0000\u0000\u0000\u009d\u00a0\u0001\u0000\u0000\u0000\u009e\u009c"+
		"\u0001\u0000\u0000\u0000\u009e\u009f\u0001\u0000\u0000\u0000\u009f\u00a1"+
		"\u0001\u0000\u0000\u0000\u00a0\u009e\u0001\u0000\u0000\u0000\u00a1\u00a2"+
		"\u0006\b\b\u0000\u00a2\u0012\u0001\u0000\u0000\u0000\u00a3\u00a4\u0005"+
		"*\u0000\u0000\u00a4\u00a5\u0005*\u0000\u0000\u00a5\u00a9\u0001\u0000\u0000"+
		"\u0000\u00a6\u00a8\u0003%\u0012\u0000\u00a7\u00a6\u0001\u0000\u0000\u0000"+
		"\u00a8\u00ab\u0001\u0000\u0000\u0000\u00a9\u00a7\u0001\u0000\u0000\u0000"+
		"\u00a9\u00aa\u0001\u0000\u0000\u0000\u00aa\u00ac\u0001\u0000\u0000\u0000"+
		"\u00ab\u00a9\u0001\u0000\u0000\u0000\u00ac\u00ad\u0005*\u0000\u0000\u00ad"+
		"\u00ba\u0005*\u0000\u0000\u00ae\u00af\u0005_\u0000\u0000\u00af\u00b0\u0005"+
		"_\u0000\u0000\u00b0\u00b4\u0001\u0000\u0000\u0000\u00b1\u00b3\u0003%\u0012"+
		"\u0000\u00b2\u00b1\u0001\u0000\u0000\u0000\u00b3\u00b6\u0001\u0000\u0000"+
		"\u0000\u00b4\u00b2\u0001\u0000\u0000\u0000\u00b4\u00b5\u0001\u0000\u0000"+
		"\u0000\u00b5\u00b7\u0001\u0000\u0000\u0000\u00b6\u00b4\u0001\u0000\u0000"+
		"\u0000\u00b7\u00b8\u0005_\u0000\u0000\u00b8\u00ba\u0005_\u0000\u0000\u00b9"+
		"\u00a3\u0001\u0000\u0000\u0000\u00b9\u00ae\u0001\u0000\u0000\u0000\u00ba"+
		"\u00bb\u0001\u0000\u0000\u0000\u00bb\u00bc\u0006\t\t\u0000\u00bc\u0014"+
		"\u0001\u0000\u0000\u0000\u00bd\u00c1\u0005*\u0000\u0000\u00be\u00c0\u0003"+
		"%\u0012\u0000\u00bf\u00be\u0001\u0000\u0000\u0000\u00c0\u00c3\u0001\u0000"+
		"\u0000\u0000\u00c1\u00bf\u0001\u0000\u0000\u0000\u00c1\u00c2\u0001\u0000"+
		"\u0000\u0000\u00c2\u00c4\u0001\u0000\u0000\u0000\u00c3\u00c1\u0001\u0000"+
		"\u0000\u0000\u00c4\u00ce\u0005*\u0000\u0000\u00c5\u00c9\u0005_\u0000\u0000"+
		"\u00c6\u00c8\u0003%\u0012\u0000\u00c7\u00c6\u0001\u0000\u0000\u0000\u00c8"+
		"\u00cb\u0001\u0000\u0000\u0000\u00c9\u00c7\u0001\u0000\u0000\u0000\u00c9"+
		"\u00ca\u0001\u0000\u0000\u0000\u00ca\u00cc\u0001\u0000\u0000\u0000\u00cb"+
		"\u00c9\u0001\u0000\u0000\u0000\u00cc\u00ce\u0005_\u0000\u0000\u00cd\u00bd"+
		"\u0001\u0000\u0000\u0000\u00cd\u00c5\u0001\u0000\u0000\u0000\u00ce\u00cf"+
		"\u0001\u0000\u0000\u0000\u00cf\u00d0\u0006\n\n\u0000\u00d0\u0016\u0001"+
		"\u0000\u0000\u0000\u00d1\u00d5\u0005[\u0000\u0000\u00d2\u00d4\u0003%\u0012"+
		"\u0000\u00d3\u00d2\u0001\u0000\u0000\u0000\u00d4\u00d7\u0001\u0000\u0000"+
		"\u0000\u00d5\u00d3\u0001\u0000\u0000\u0000\u00d5\u00d6\u0001\u0000\u0000"+
		"\u0000\u00d6\u00d8\u0001\u0000\u0000\u0000\u00d7\u00d5\u0001\u0000\u0000"+
		"\u0000\u00d8\u00d9\u0005]\u0000\u0000\u00d9\u0018\u0001\u0000\u0000\u0000"+
		"\u00da\u00db\u0005(\u0000\u0000\u00db\u00dc\u0005h\u0000\u0000\u00dc\u00dd"+
		"\u0005t\u0000\u0000\u00dd\u00de\u0005t\u0000\u0000\u00de\u00df\u0005p"+
		"\u0000\u0000\u00df\u00e1\u0001\u0000\u0000\u0000\u00e0\u00e2\u0005s\u0000"+
		"\u0000\u00e1\u00e0\u0001\u0000\u0000\u0000\u00e1\u00e2\u0001\u0000\u0000"+
		"\u0000\u00e2\u00e3\u0001\u0000\u0000\u0000\u00e3\u00e4\u0005:\u0000\u0000"+
		"\u00e4\u00e5\u0005/\u0000\u0000\u00e5\u00e6\u0005/\u0000\u0000\u00e6\u00ea"+
		"\u0001\u0000\u0000\u0000\u00e7\u00e9\u0003#\u0011\u0000\u00e8\u00e7\u0001"+
		"\u0000\u0000\u0000\u00e9\u00ec\u0001\u0000\u0000\u0000\u00ea\u00e8\u0001"+
		"\u0000\u0000\u0000\u00ea\u00eb\u0001\u0000\u0000\u0000\u00eb\u00ed\u0001"+
		"\u0000\u0000\u0000\u00ec\u00ea\u0001\u0000\u0000\u0000\u00ed\u00ee\u0005"+
		")\u0000\u0000\u00ee\u001a\u0001\u0000\u0000\u0000\u00ef\u00f3\u0005(\u0000"+
		"\u0000\u00f0\u00f2\t\u0000\u0000\u0000\u00f1\u00f0\u0001\u0000\u0000\u0000"+
		"\u00f2\u00f5\u0001\u0000\u0000\u0000\u00f3\u00f4\u0001\u0000\u0000\u0000"+
		"\u00f3\u00f1\u0001\u0000\u0000\u0000\u00f4\u00f6\u0001\u0000\u0000\u0000"+
		"\u00f5\u00f3\u0001\u0000\u0000\u0000\u00f6\u00f7\u0005)\u0000\u0000\u00f7"+
		"\u001c\u0001\u0000\u0000\u0000\u00f8\u00f9\u0003\u0017\u000b\u0000\u00f9"+
		"\u00fa\u0003\u0019\f\u0000\u00fa\u00fb\u0006\u000e\u000b\u0000\u00fb\u001e"+
		"\u0001\u0000\u0000\u0000\u00fc\u00fd\u0003\u0017\u000b\u0000\u00fd\u00fe"+
		"\u0003\u001b\r\u0000\u00fe\u00ff\u0006\u000f\f\u0000\u00ff \u0001\u0000"+
		"\u0000\u0000\u0100\u0101\t\u0000\u0000\u0000\u0101\u0102\u0006\u0010\r"+
		"\u0000\u0102\"\u0001\u0000\u0000\u0000\u0103\u0104\u0007\u0000\u0000\u0000"+
		"\u0104$\u0001\u0000\u0000\u0000\u0105\u0106\b\u0001\u0000\u0000\u0106"+
		"&\u0001\u0000\u0000\u0000\u0107\u010b\u0005\n\u0000\u0000\u0108\u0109"+
		"\u0005\r\u0000\u0000\u0109\u010b\u0005\n\u0000\u0000\u010a\u0107\u0001"+
		"\u0000\u0000\u0000\u010a\u0108\u0001\u0000\u0000\u0000\u010b(\u0001\u0000"+
		"\u0000\u0000\u0015\u0000/;HVeu\u0083\u008f\u009e\u00a9\u00b4\u00b9\u00c1"+
		"\u00c9\u00cd\u00d5\u00e1\u00ea\u00f3\u010a\u000e\u0001\u0000\u0000\u0001"+
		"\u0001\u0001\u0001\u0002\u0002\u0001\u0003\u0003\u0001\u0004\u0004\u0001"+
		"\u0005\u0005\u0001\u0006\u0006\u0001\u0007\u0007\u0001\b\b\u0001\t\t\u0001"+
		"\n\n\u0001\u000e\u000b\u0001\u000f\f\u0001\u0010\r";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}