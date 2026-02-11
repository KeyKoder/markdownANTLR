// Generated from C:/Users/victo/Documents/uni/urjc/pl/markdownANTLR/src/FernandezMontanoLexer.g4 by ANTLR 4.13.2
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
		HYPERLINK=15, HYPERLINK_INVALID=16, UL=17, PLAINTEXT=18, LI=19, LI_TEXT=20, 
		LI_END=21, UL_END=22;
	public static final int
		UL_MODE=1;
	public static String[] channelNames = {
		"DEFAULT_TOKEN_CHANNEL", "HIDDEN"
	};

	public static String[] modeNames = {
		"DEFAULT_MODE", "UL_MODE"
	};

	private static String[] makeRuleNames() {
		return new String[] {
			"H1", "H2", "H3", "H4", "H5", "H6", "HR", "CODE", "BLOCKQUOTE", "START_BOLD", 
			"START_ITAL", "HYPERLINK_START", "HYPERLINK_END", "HYPERLINK_END_INVALID", 
			"HYPERLINK", "HYPERLINK_INVALID", "UL", "PLAINTEXT", "URL_VALID_CHARS", 
			"CHAR_NOT_NL", "NL", "LI", "LI_TEXT", "LI_END", "UL_END"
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


	public FernandezMontanoLexer(CharStream input) {
		super(input);
		_interp = new LexerATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@Override
	public String getGrammarFileName() { return "FernandezMontanoLexer.g4"; }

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
			UL_action((RuleContext)_localctx, actionIndex);
			break;
		case 17:
			PLAINTEXT_action((RuleContext)_localctx, actionIndex);
			break;
		case 21:
			LI_action((RuleContext)_localctx, actionIndex);
			break;
		case 22:
			LI_TEXT_action((RuleContext)_localctx, actionIndex);
			break;
		case 23:
			LI_END_action((RuleContext)_localctx, actionIndex);
			break;
		case 24:
			UL_END_action((RuleContext)_localctx, actionIndex);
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
	private void UL_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 13:
			 System.out.print("<ul>\n<li>"); 
			break;
		}
	}
	private void PLAINTEXT_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 14:
			 System.out.print(getText()); 
			break;
		}
	}
	private void LI_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 15:
			 System.out.print("<li>"); 
			break;
		}
	}
	private void LI_TEXT_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 16:
			 System.out.print(getText()); 
			break;
		}
	}
	private void LI_END_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 17:
			 System.out.println("</li>"); 
			break;
		}
	}
	private void UL_END_action(RuleContext _localctx, int actionIndex) {
		switch (actionIndex) {
		case 18:
			 System.out.println("</li>\n</ul>"); 
			break;
		}
	}

	public static final String _serializedATN =
		"\u0004\u0000\u0016\u0134\u0006\uffff\uffff\u0006\uffff\uffff\u0002\u0000"+
		"\u0007\u0000\u0002\u0001\u0007\u0001\u0002\u0002\u0007\u0002\u0002\u0003"+
		"\u0007\u0003\u0002\u0004\u0007\u0004\u0002\u0005\u0007\u0005\u0002\u0006"+
		"\u0007\u0006\u0002\u0007\u0007\u0007\u0002\b\u0007\b\u0002\t\u0007\t\u0002"+
		"\n\u0007\n\u0002\u000b\u0007\u000b\u0002\f\u0007\f\u0002\r\u0007\r\u0002"+
		"\u000e\u0007\u000e\u0002\u000f\u0007\u000f\u0002\u0010\u0007\u0010\u0002"+
		"\u0011\u0007\u0011\u0002\u0012\u0007\u0012\u0002\u0013\u0007\u0013\u0002"+
		"\u0014\u0007\u0014\u0002\u0015\u0007\u0015\u0002\u0016\u0007\u0016\u0002"+
		"\u0017\u0007\u0017\u0002\u0018\u0007\u0018\u0001\u0000\u0001\u0000\u0001"+
		"\u0000\u0001\u0000\u0005\u00009\b\u0000\n\u0000\f\u0000<\t\u0000\u0001"+
		"\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0005\u0001E\b\u0001\n\u0001\f\u0001H\t\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0005\u0002R\b\u0002\n\u0002\f\u0002U\t\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0005\u0003`\b\u0003\n\u0003\f\u0003c\t\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0005\u0004o\b\u0004\n\u0004"+
		"\f\u0004r\t\u0004\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0005\u0005\u007f\b\u0005\n\u0005\f\u0005\u0082\t\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0003\u0006\u008f\b\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0005\u0007\u0099\b\u0007\n\u0007\f\u0007\u009c"+
		"\t\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0005\b\u00a8\b\b\n\b\f\b\u00ab"+
		"\t\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0005\t\u00b3\b\t"+
		"\n\t\f\t\u00b6\t\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0005"+
		"\t\u00be\b\t\n\t\f\t\u00c1\t\t\u0001\t\u0001\t\u0003\t\u00c5\b\t\u0001"+
		"\t\u0001\t\u0001\n\u0001\n\u0005\n\u00cb\b\n\n\n\f\n\u00ce\t\n\u0001\n"+
		"\u0001\n\u0001\n\u0005\n\u00d3\b\n\n\n\f\n\u00d6\t\n\u0001\n\u0003\n\u00d9"+
		"\b\n\u0001\n\u0001\n\u0001\u000b\u0001\u000b\u0005\u000b\u00df\b\u000b"+
		"\n\u000b\f\u000b\u00e2\t\u000b\u0001\u000b\u0001\u000b\u0001\f\u0001\f"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u00ed\b\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0005\f\u00f4\b\f\n\f\f\f\u00f7\t\f\u0001\f"+
		"\u0001\f\u0001\r\u0001\r\u0005\r\u00fd\b\r\n\r\f\r\u0100\t\r\u0001\r\u0001"+
		"\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0012\u0001\u0012\u0001\u0013\u0001\u0013\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0003\u0014\u011d\b\u0014\u0001\u0015\u0001\u0015\u0001\u0015"+
		"\u0001\u0015\u0001\u0015\u0001\u0016\u0005\u0016\u0125\b\u0016\n\u0016"+
		"\f\u0016\u0128\t\u0016\u0001\u0016\u0001\u0016\u0001\u0017\u0001\u0017"+
		"\u0001\u0017\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018"+
		"\u0001\u0018\u0002\u009a\u00fe\u0000\u0019\u0002\u0001\u0004\u0002\u0006"+
		"\u0003\b\u0004\n\u0005\f\u0006\u000e\u0007\u0010\b\u0012\t\u0014\n\u0016"+
		"\u000b\u0018\f\u001a\r\u001c\u000e\u001e\u000f \u0010\"\u0011$\u0012&"+
		"\u0000(\u0000*\u0000,\u0013.\u00140\u00152\u0016\u0002\u0000\u0001\u0003"+
		"\u0006\u0000%&-:??AZ__az\u0002\u0000\n\n\r\r\u0003\u0000\n\n\r\r--\u0145"+
		"\u0000\u0002\u0001\u0000\u0000\u0000\u0000\u0004\u0001\u0000\u0000\u0000"+
		"\u0000\u0006\u0001\u0000\u0000\u0000\u0000\b\u0001\u0000\u0000\u0000\u0000"+
		"\n\u0001\u0000\u0000\u0000\u0000\f\u0001\u0000\u0000\u0000\u0000\u000e"+
		"\u0001\u0000\u0000\u0000\u0000\u0010\u0001\u0000\u0000\u0000\u0000\u0012"+
		"\u0001\u0000\u0000\u0000\u0000\u0014\u0001\u0000\u0000\u0000\u0000\u0016"+
		"\u0001\u0000\u0000\u0000\u0000\u0018\u0001\u0000\u0000\u0000\u0000\u001a"+
		"\u0001\u0000\u0000\u0000\u0000\u001c\u0001\u0000\u0000\u0000\u0000\u001e"+
		"\u0001\u0000\u0000\u0000\u0000 \u0001\u0000\u0000\u0000\u0000\"\u0001"+
		"\u0000\u0000\u0000\u0000$\u0001\u0000\u0000\u0000\u0001,\u0001\u0000\u0000"+
		"\u0000\u0001.\u0001\u0000\u0000\u0000\u00010\u0001\u0000\u0000\u0000\u0001"+
		"2\u0001\u0000\u0000\u0000\u00024\u0001\u0000\u0000\u0000\u0004?\u0001"+
		"\u0000\u0000\u0000\u0006K\u0001\u0000\u0000\u0000\bX\u0001\u0000\u0000"+
		"\u0000\nf\u0001\u0000\u0000\u0000\fu\u0001\u0000\u0000\u0000\u000e\u008e"+
		"\u0001\u0000\u0000\u0000\u0010\u0093\u0001\u0000\u0000\u0000\u0012\u00a3"+
		"\u0001\u0000\u0000\u0000\u0014\u00c4\u0001\u0000\u0000\u0000\u0016\u00d8"+
		"\u0001\u0000\u0000\u0000\u0018\u00dc\u0001\u0000\u0000\u0000\u001a\u00e5"+
		"\u0001\u0000\u0000\u0000\u001c\u00fa\u0001\u0000\u0000\u0000\u001e\u0103"+
		"\u0001\u0000\u0000\u0000 \u0107\u0001\u0000\u0000\u0000\"\u010b\u0001"+
		"\u0000\u0000\u0000$\u0112\u0001\u0000\u0000\u0000&\u0115\u0001\u0000\u0000"+
		"\u0000(\u0117\u0001\u0000\u0000\u0000*\u011c\u0001\u0000\u0000\u0000,"+
		"\u011e\u0001\u0000\u0000\u0000.\u0126\u0001\u0000\u0000\u00000\u012b\u0001"+
		"\u0000\u0000\u00002\u012e\u0001\u0000\u0000\u000045\u0005#\u0000\u0000"+
		"56\u0005 \u0000\u00006:\u0001\u0000\u0000\u000079\u0003(\u0013\u00008"+
		"7\u0001\u0000\u0000\u00009<\u0001\u0000\u0000\u0000:8\u0001\u0000\u0000"+
		"\u0000:;\u0001\u0000\u0000\u0000;=\u0001\u0000\u0000\u0000<:\u0001\u0000"+
		"\u0000\u0000=>\u0006\u0000\u0000\u0000>\u0003\u0001\u0000\u0000\u0000"+
		"?@\u0005#\u0000\u0000@A\u0005#\u0000\u0000AB\u0005 \u0000\u0000BF\u0001"+
		"\u0000\u0000\u0000CE\u0003(\u0013\u0000DC\u0001\u0000\u0000\u0000EH\u0001"+
		"\u0000\u0000\u0000FD\u0001\u0000\u0000\u0000FG\u0001\u0000\u0000\u0000"+
		"GI\u0001\u0000\u0000\u0000HF\u0001\u0000\u0000\u0000IJ\u0006\u0001\u0001"+
		"\u0000J\u0005\u0001\u0000\u0000\u0000KL\u0005#\u0000\u0000LM\u0005#\u0000"+
		"\u0000MN\u0005#\u0000\u0000NO\u0005 \u0000\u0000OS\u0001\u0000\u0000\u0000"+
		"PR\u0003(\u0013\u0000QP\u0001\u0000\u0000\u0000RU\u0001\u0000\u0000\u0000"+
		"SQ\u0001\u0000\u0000\u0000ST\u0001\u0000\u0000\u0000TV\u0001\u0000\u0000"+
		"\u0000US\u0001\u0000\u0000\u0000VW\u0006\u0002\u0002\u0000W\u0007\u0001"+
		"\u0000\u0000\u0000XY\u0005#\u0000\u0000YZ\u0005#\u0000\u0000Z[\u0005#"+
		"\u0000\u0000[\\\u0005#\u0000\u0000\\]\u0005 \u0000\u0000]a\u0001\u0000"+
		"\u0000\u0000^`\u0003(\u0013\u0000_^\u0001\u0000\u0000\u0000`c\u0001\u0000"+
		"\u0000\u0000a_\u0001\u0000\u0000\u0000ab\u0001\u0000\u0000\u0000bd\u0001"+
		"\u0000\u0000\u0000ca\u0001\u0000\u0000\u0000de\u0006\u0003\u0003\u0000"+
		"e\t\u0001\u0000\u0000\u0000fg\u0005#\u0000\u0000gh\u0005#\u0000\u0000"+
		"hi\u0005#\u0000\u0000ij\u0005#\u0000\u0000jk\u0005#\u0000\u0000kl\u0005"+
		" \u0000\u0000lp\u0001\u0000\u0000\u0000mo\u0003(\u0013\u0000nm\u0001\u0000"+
		"\u0000\u0000or\u0001\u0000\u0000\u0000pn\u0001\u0000\u0000\u0000pq\u0001"+
		"\u0000\u0000\u0000qs\u0001\u0000\u0000\u0000rp\u0001\u0000\u0000\u0000"+
		"st\u0006\u0004\u0004\u0000t\u000b\u0001\u0000\u0000\u0000uv\u0005#\u0000"+
		"\u0000vw\u0005#\u0000\u0000wx\u0005#\u0000\u0000xy\u0005#\u0000\u0000"+
		"yz\u0005#\u0000\u0000z{\u0005#\u0000\u0000{|\u0005 \u0000\u0000|\u0080"+
		"\u0001\u0000\u0000\u0000}\u007f\u0003(\u0013\u0000~}\u0001\u0000\u0000"+
		"\u0000\u007f\u0082\u0001\u0000\u0000\u0000\u0080~\u0001\u0000\u0000\u0000"+
		"\u0080\u0081\u0001\u0000\u0000\u0000\u0081\u0083\u0001\u0000\u0000\u0000"+
		"\u0082\u0080\u0001\u0000\u0000\u0000\u0083\u0084\u0006\u0005\u0005\u0000"+
		"\u0084\r\u0001\u0000\u0000\u0000\u0085\u0086\u0005*\u0000\u0000\u0086"+
		"\u0087\u0005*\u0000\u0000\u0087\u008f\u0005*\u0000\u0000\u0088\u0089\u0005"+
		"-\u0000\u0000\u0089\u008a\u0005-\u0000\u0000\u008a\u008f\u0005-\u0000"+
		"\u0000\u008b\u008c\u0005_\u0000\u0000\u008c\u008d\u0005_\u0000\u0000\u008d"+
		"\u008f\u0005_\u0000\u0000\u008e\u0085\u0001\u0000\u0000\u0000\u008e\u0088"+
		"\u0001\u0000\u0000\u0000\u008e\u008b\u0001\u0000\u0000\u0000\u008f\u0090"+
		"\u0001\u0000\u0000\u0000\u0090\u0091\u0003*\u0014\u0000\u0091\u0092\u0006"+
		"\u0006\u0006\u0000\u0092\u000f\u0001\u0000\u0000\u0000\u0093\u0094\u0005"+
		"~\u0000\u0000\u0094\u0095\u0005~\u0000\u0000\u0095\u0096\u0005~\u0000"+
		"\u0000\u0096\u009a\u0001\u0000\u0000\u0000\u0097\u0099\t\u0000\u0000\u0000"+
		"\u0098\u0097\u0001\u0000\u0000\u0000\u0099\u009c\u0001\u0000\u0000\u0000"+
		"\u009a\u009b\u0001\u0000\u0000\u0000\u009a\u0098\u0001\u0000\u0000\u0000"+
		"\u009b\u009d\u0001\u0000\u0000\u0000\u009c\u009a\u0001\u0000\u0000\u0000"+
		"\u009d\u009e\u0005~\u0000\u0000\u009e\u009f\u0005~\u0000\u0000\u009f\u00a0"+
		"\u0005~\u0000\u0000\u00a0\u00a1\u0001\u0000\u0000\u0000\u00a1\u00a2\u0006"+
		"\u0007\u0007\u0000\u00a2\u0011\u0001\u0000\u0000\u0000\u00a3\u00a4\u0005"+
		">\u0000\u0000\u00a4\u00a5\u0005 \u0000\u0000\u00a5\u00a9\u0001\u0000\u0000"+
		"\u0000\u00a6\u00a8\u0003(\u0013\u0000\u00a7\u00a6\u0001\u0000\u0000\u0000"+
		"\u00a8\u00ab\u0001\u0000\u0000\u0000\u00a9\u00a7\u0001\u0000\u0000\u0000"+
		"\u00a9\u00aa\u0001\u0000\u0000\u0000\u00aa\u00ac\u0001\u0000\u0000\u0000"+
		"\u00ab\u00a9\u0001\u0000\u0000\u0000\u00ac\u00ad\u0006\b\b\u0000\u00ad"+
		"\u0013\u0001\u0000\u0000\u0000\u00ae\u00af\u0005*\u0000\u0000\u00af\u00b0"+
		"\u0005*\u0000\u0000\u00b0\u00b4\u0001\u0000\u0000\u0000\u00b1\u00b3\u0003"+
		"(\u0013\u0000\u00b2\u00b1\u0001\u0000\u0000\u0000\u00b3\u00b6\u0001\u0000"+
		"\u0000\u0000\u00b4\u00b2\u0001\u0000\u0000\u0000\u00b4\u00b5\u0001\u0000"+
		"\u0000\u0000\u00b5\u00b7\u0001\u0000\u0000\u0000\u00b6\u00b4\u0001\u0000"+
		"\u0000\u0000\u00b7\u00b8\u0005*\u0000\u0000\u00b8\u00c5\u0005*\u0000\u0000"+
		"\u00b9\u00ba\u0005_\u0000\u0000\u00ba\u00bb\u0005_\u0000\u0000\u00bb\u00bf"+
		"\u0001\u0000\u0000\u0000\u00bc\u00be\u0003(\u0013\u0000\u00bd\u00bc\u0001"+
		"\u0000\u0000\u0000\u00be\u00c1\u0001\u0000\u0000\u0000\u00bf\u00bd\u0001"+
		"\u0000\u0000\u0000\u00bf\u00c0\u0001\u0000\u0000\u0000\u00c0\u00c2\u0001"+
		"\u0000\u0000\u0000\u00c1\u00bf\u0001\u0000\u0000\u0000\u00c2\u00c3\u0005"+
		"_\u0000\u0000\u00c3\u00c5\u0005_\u0000\u0000\u00c4\u00ae\u0001\u0000\u0000"+
		"\u0000\u00c4\u00b9\u0001\u0000\u0000\u0000\u00c5\u00c6\u0001\u0000\u0000"+
		"\u0000\u00c6\u00c7\u0006\t\t\u0000\u00c7\u0015\u0001\u0000\u0000\u0000"+
		"\u00c8\u00cc\u0005*\u0000\u0000\u00c9\u00cb\u0003(\u0013\u0000\u00ca\u00c9"+
		"\u0001\u0000\u0000\u0000\u00cb\u00ce\u0001\u0000\u0000\u0000\u00cc\u00ca"+
		"\u0001\u0000\u0000\u0000\u00cc\u00cd\u0001\u0000\u0000\u0000\u00cd\u00cf"+
		"\u0001\u0000\u0000\u0000\u00ce\u00cc\u0001\u0000\u0000\u0000\u00cf\u00d9"+
		"\u0005*\u0000\u0000\u00d0\u00d4\u0005_\u0000\u0000\u00d1\u00d3\u0003("+
		"\u0013\u0000\u00d2\u00d1\u0001\u0000\u0000\u0000\u00d3\u00d6\u0001\u0000"+
		"\u0000\u0000\u00d4\u00d2\u0001\u0000\u0000\u0000\u00d4\u00d5\u0001\u0000"+
		"\u0000\u0000\u00d5\u00d7\u0001\u0000\u0000\u0000\u00d6\u00d4\u0001\u0000"+
		"\u0000\u0000\u00d7\u00d9\u0005_\u0000\u0000\u00d8\u00c8\u0001\u0000\u0000"+
		"\u0000\u00d8\u00d0\u0001\u0000\u0000\u0000\u00d9\u00da\u0001\u0000\u0000"+
		"\u0000\u00da\u00db\u0006\n\n\u0000\u00db\u0017\u0001\u0000\u0000\u0000"+
		"\u00dc\u00e0\u0005[\u0000\u0000\u00dd\u00df\u0003(\u0013\u0000\u00de\u00dd"+
		"\u0001\u0000\u0000\u0000\u00df\u00e2\u0001\u0000\u0000\u0000\u00e0\u00de"+
		"\u0001\u0000\u0000\u0000\u00e0\u00e1\u0001\u0000\u0000\u0000\u00e1\u00e3"+
		"\u0001\u0000\u0000\u0000\u00e2\u00e0\u0001\u0000\u0000\u0000\u00e3\u00e4"+
		"\u0005]\u0000\u0000\u00e4\u0019\u0001\u0000\u0000\u0000\u00e5\u00e6\u0005"+
		"(\u0000\u0000\u00e6\u00e7\u0005h\u0000\u0000\u00e7\u00e8\u0005t\u0000"+
		"\u0000\u00e8\u00e9\u0005t\u0000\u0000\u00e9\u00ea\u0005p\u0000\u0000\u00ea"+
		"\u00ec\u0001\u0000\u0000\u0000\u00eb\u00ed\u0005s\u0000\u0000\u00ec\u00eb"+
		"\u0001\u0000\u0000\u0000\u00ec\u00ed\u0001\u0000\u0000\u0000\u00ed\u00ee"+
		"\u0001\u0000\u0000\u0000\u00ee\u00ef\u0005:\u0000\u0000\u00ef\u00f0\u0005"+
		"/\u0000\u0000\u00f0\u00f1\u0005/\u0000\u0000\u00f1\u00f5\u0001\u0000\u0000"+
		"\u0000\u00f2\u00f4\u0003&\u0012\u0000\u00f3\u00f2\u0001\u0000\u0000\u0000"+
		"\u00f4\u00f7\u0001\u0000\u0000\u0000\u00f5\u00f3\u0001\u0000\u0000\u0000"+
		"\u00f5\u00f6\u0001\u0000\u0000\u0000\u00f6\u00f8\u0001\u0000\u0000\u0000"+
		"\u00f7\u00f5\u0001\u0000\u0000\u0000\u00f8\u00f9\u0005)\u0000\u0000\u00f9"+
		"\u001b\u0001\u0000\u0000\u0000\u00fa\u00fe\u0005(\u0000\u0000\u00fb\u00fd"+
		"\t\u0000\u0000\u0000\u00fc\u00fb\u0001\u0000\u0000\u0000\u00fd\u0100\u0001"+
		"\u0000\u0000\u0000\u00fe\u00ff\u0001\u0000\u0000\u0000\u00fe\u00fc\u0001"+
		"\u0000\u0000\u0000\u00ff\u0101\u0001\u0000\u0000\u0000\u0100\u00fe\u0001"+
		"\u0000\u0000\u0000\u0101\u0102\u0005)\u0000\u0000\u0102\u001d\u0001\u0000"+
		"\u0000\u0000\u0103\u0104\u0003\u0018\u000b\u0000\u0104\u0105\u0003\u001a"+
		"\f\u0000\u0105\u0106\u0006\u000e\u000b\u0000\u0106\u001f\u0001\u0000\u0000"+
		"\u0000\u0107\u0108\u0003\u0018\u000b\u0000\u0108\u0109\u0003\u001c\r\u0000"+
		"\u0109\u010a\u0006\u000f\f\u0000\u010a!\u0001\u0000\u0000\u0000\u010b"+
		"\u010c\u0005-\u0000\u0000\u010c\u010d\u0005 \u0000\u0000\u010d\u010e\u0001"+
		"\u0000\u0000\u0000\u010e\u010f\u0006\u0010\r\u0000\u010f\u0110\u0001\u0000"+
		"\u0000\u0000\u0110\u0111\u0006\u0010\u000e\u0000\u0111#\u0001\u0000\u0000"+
		"\u0000\u0112\u0113\t\u0000\u0000\u0000\u0113\u0114\u0006\u0011\u000f\u0000"+
		"\u0114%\u0001\u0000\u0000\u0000\u0115\u0116\u0007\u0000\u0000\u0000\u0116"+
		"\'\u0001\u0000\u0000\u0000\u0117\u0118\b\u0001\u0000\u0000\u0118)\u0001"+
		"\u0000\u0000\u0000\u0119\u011d\u0005\n\u0000\u0000\u011a\u011b\u0005\r"+
		"\u0000\u0000\u011b\u011d\u0005\n\u0000\u0000\u011c\u0119\u0001\u0000\u0000"+
		"\u0000\u011c\u011a\u0001\u0000\u0000\u0000\u011d+\u0001\u0000\u0000\u0000"+
		"\u011e\u011f\u0005-\u0000\u0000\u011f\u0120\u0005 \u0000\u0000\u0120\u0121"+
		"\u0001\u0000\u0000\u0000\u0121\u0122\u0006\u0015\u0010\u0000\u0122-\u0001"+
		"\u0000\u0000\u0000\u0123\u0125\b\u0002\u0000\u0000\u0124\u0123\u0001\u0000"+
		"\u0000\u0000\u0125\u0128\u0001\u0000\u0000\u0000\u0126\u0124\u0001\u0000"+
		"\u0000\u0000\u0126\u0127\u0001\u0000\u0000\u0000\u0127\u0129\u0001\u0000"+
		"\u0000\u0000\u0128\u0126\u0001\u0000\u0000\u0000\u0129\u012a\u0006\u0016"+
		"\u0011\u0000\u012a/\u0001\u0000\u0000\u0000\u012b\u012c\u0003*\u0014\u0000"+
		"\u012c\u012d\u0006\u0017\u0012\u0000\u012d1\u0001\u0000\u0000\u0000\u012e"+
		"\u012f\u0003*\u0014\u0000\u012f\u0130\u0003*\u0014\u0000\u0130\u0131\u0006"+
		"\u0018\u0013\u0000\u0131\u0132\u0001\u0000\u0000\u0000\u0132\u0133\u0006"+
		"\u0018\u0014\u0000\u01333\u0001\u0000\u0000\u0000\u0017\u0000\u0001:F"+
		"Sap\u0080\u008e\u009a\u00a9\u00b4\u00bf\u00c4\u00cc\u00d4\u00d8\u00e0"+
		"\u00ec\u00f5\u00fe\u011c\u0126\u0015\u0001\u0000\u0000\u0001\u0001\u0001"+
		"\u0001\u0002\u0002\u0001\u0003\u0003\u0001\u0004\u0004\u0001\u0005\u0005"+
		"\u0001\u0006\u0006\u0001\u0007\u0007\u0001\b\b\u0001\t\t\u0001\n\n\u0001"+
		"\u000e\u000b\u0001\u000f\f\u0001\u0010\r\u0005\u0001\u0000\u0001\u0011"+
		"\u000e\u0001\u0015\u000f\u0001\u0016\u0010\u0001\u0017\u0011\u0001\u0018"+
		"\u0012\u0004\u0000\u0000";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}