lexer grammar FernandezMontanoLexer;

//TODO PROBAR MODOS


//r : .*;
//r : (H1 | H2 | H3 | H4 | H5 | H6 | HR | START_BOLD | START_ITAL | BLOCKQUOTE | CODE | HYPERLINK | HYPERLINK_INVALID | UL | PLAINTEXT)*;

H1 : '# ' CHAR_NOT_NL* { System.out.print("<h1>" + getText().substring(2) + "</h1>"); };
H2 : '## ' CHAR_NOT_NL* { System.out.print("<h2>" + getText().substring(3) + "</h2>"); };
H3 : '### ' CHAR_NOT_NL* { System.out.print("<h3>" + getText().substring(4) + "</h3>"); };
H4 : '#### ' CHAR_NOT_NL* { System.out.print("<h4>" + getText().substring(5) + "</h4>"); };
H5 : '##### ' CHAR_NOT_NL* { System.out.print("<h5>" + getText().substring(6) + "</h5>"); };
H6 : '###### ' CHAR_NOT_NL* { System.out.print("<h6>" + getText().substring(7) + "</h6>"); };

HR : ('***'|'---'|'___') NL { System.out.println("<hr>"); };

CODE : '~~~' .*? '~~~' { System.out.print("<code><pre>" + getText().substring(3, getText().length()-3) + "</pre></code>"); };

BLOCKQUOTE : '> ' CHAR_NOT_NL* { System.out.print("<blockquote>" + getText().substring(2) + "</blockquote>"); };

START_BOLD : (('**' CHAR_NOT_NL* '**') | ('__' CHAR_NOT_NL* '__')) { System.out.print("<span class=\"bold\">" + getText().substring(2,getText().length()-2) + "</span>"); };
START_ITAL : (('*' CHAR_NOT_NL* '*' ) | ('_' CHAR_NOT_NL* '_' )) { System.out.print("<span class=\"ital\">" + getText().substring(2,getText().length()-2) + "</span>"); };

HYPERLINK_START : '[' CHAR_NOT_NL* ']';
HYPERLINK_END : '(' ('http' 's'? '://') URL_VALID_CHARS* ')';
HYPERLINK_END_INVALID : '(' .*? ')';

HYPERLINK : HYPERLINK_START HYPERLINK_END { System.out.print("<a href=\"" + getText().substring(getText().lastIndexOf("(")+1, getText().length()-1) + "\">" + getText().substring(1, getText().lastIndexOf("(")-1) + "</a>"); };
HYPERLINK_INVALID : HYPERLINK_START HYPERLINK_END_INVALID { System.out.print("<a href=\"" + getText().substring(getText().lastIndexOf("(")+1, getText().length()-1) + "\">" + getText().substring(1, getText().lastIndexOf("(")-1) + "(URL enlace aparentemente incorrecta)</a>"); };

UL : '- ' { System.out.print("<ul>\n<li>"); } -> pushMode(UL_MODE);

PLAINTEXT : . { System.out.print(getText()); };

fragment
URL_VALID_CHARS : [a-zA-Z0-9\-_.:/&?%];

fragment
CHAR_NOT_NL : ~('\n'|'\r');

fragment
NL : '\n'|'\r\n';


mode UL_MODE;
LI : '- ' { System.out.print("<li>"); };
LI_TEXT : ~('-'|'\n'|'\r')*  { System.out.print(getText()); };
LI_END : NL { System.out.println("</li>"); };
// here we add the </li> to the output because ANTLR matches the longest sequence
UL_END : NL NL { System.out.println("</li>\n</ul>"); } -> popMode;

//mode BOLD;
//END_BOLD : ('**'|'__') -> popMode;
//OTHER_BOLD : . { System.out.println("<span class="bold">" + getText() + "</span>"); };
//
//mode ITAL;
//END_ITAL : ('*'|'_') -> popMode;
//OTHER_ITAL : . { System.out.println("<span class="ital">" + getText() + "</span>"); };
//
