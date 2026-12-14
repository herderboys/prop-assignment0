# Tokenizer, parser and interpreter in Java

Assignment 0 in PROP (Programming Paradigms) at DSV, Stockholm University, 2026.

Reads a block of assignments such as `{ a = 1 * 2 + (3 - 4) / 5; b = a - 1; }`, prints its parse tree and evaluates it. A tokenizer produces lexemes, a recursive-descent parser builds the tree, and each node evaluates itself. The grammar is right-recursive, but `-` and `/` are evaluated left-associatively.

The interfaces, `Scanner`, `Lexeme`, `Token` and `Program` were handed out with the assignment.

Run with `./check.sh` (needs a JDK).
