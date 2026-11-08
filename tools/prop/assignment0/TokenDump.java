package prop.assignment0;

/**
 * Development helper, not part of the solution: runs the Tokenizer over a file
 * and lists every lexeme until EOF. Used by ./check.sh tokens <file>.
 */
public class TokenDump {
	private static final int MAX_LEXEMES = 1000;

	public static void main(String[] args) {
		if (args.length < 1) {
			System.err.println("Usage: TokenDump <file>");
			System.exit(2);
		}
		Tokenizer tokenizer = new Tokenizer();
		int count = 0;
		try {
			tokenizer.open(args[0]);
			while (true) {
				Lexeme lexeme = tokenizer.current();
				if (lexeme == null) {
					System.out.println("!! current() returned null after " + count + " lexemes");
					return;
				}
				count++;
				System.out.printf("%4d  %-12s %s%n", count, lexeme.token(), lexeme.value());
				if (lexeme.token() == Token.EOF)
					break;
				if (count >= MAX_LEXEMES) {
					System.out.println("!! stopped after " + MAX_LEXEMES + " lexemes without reaching EOF");
					return;
				}
				tokenizer.moveNext();
				if (tokenizer.current() == lexeme) {
					System.out.println("!! moveNext() did not produce a new lexeme (current() is the same object as before)");
					return;
				}
			}
			System.out.println("-- " + count + " lexemes, ended with EOF");
		} catch (Exception e) {
			System.out.println("!! " + e.getClass().getSimpleName() + " after " + count + " lexemes: " + e.getMessage());
		} finally {
			try {
				tokenizer.close();
			} catch (Exception e) {
				System.out.println("!! close() threw " + e);
			}
		}
	}
}
