parser grammar FernandezMontanoModeParser;

options { tokenVocab=FernandezMontanoModeLexer; }

r : (H1 | H2 | H3 | H4 | H5 | H6 | HR | START_BOLD | START_ITAL | BLOCKQUOTE | CODE | HYPERLINK | HYPERLINK_INVALID | UL | LI | LI_TEXT | LI_END | UL_END | PLAINTEXT)*;
