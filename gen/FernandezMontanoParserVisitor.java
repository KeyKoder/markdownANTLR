// Generated from C:/Users/victo/Documents/uni/urjc/pl/markdownANTLR/src/FernandezMontanoParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link FernandezMontanoParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface FernandezMontanoParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link FernandezMontanoParser#r}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitR(FernandezMontanoParser.RContext ctx);
}