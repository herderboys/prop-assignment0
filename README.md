# Tokenizer, parser and interpreter for a tiny language

Assignment 0 in PROP (Programming Paradigms) at DSV, Stockholm University, fall 2026.

The program reads a small block of assignments like

```
{ a = 1 * 2 + (3 - 4) / 5;
  b = 4 - 3 - a + 6 / 5 / 2;
  c = b + a; }
```

prints the parse tree, and then evaluates it:

```
a = 1.8
b = -0.2
c = 1.6
```

It's split into the usual three steps. `Tokenizer` turns characters into lexemes, `Parser` is a recursive-descent parser (one method per grammar rule) that builds the tree out of node classes, and each node has an `evaluate` method that computes the values, keeping variables in a map as it goes.

The grammar is right-recursive (`expr = term [('+' | '-') expr]`), which would make `4 - 3 - a` evaluate as `4 - (3 - a)` if you just followed the tree. `ExpressionNode` and `TermNode` walk the chain in a loop instead, so subtraction and division come out left-associative like they should.

The interfaces, `Scanner`, `Lexeme`, `Token` and `Program` were handed out with the assignment. The rest is mine.

## Running it

Needs a JDK (I used 24).

```
./check.sh             # build, run data/program2.txt, diff against the expected output
./check.sh some/file   # run on any input file
./check.sh tokens      # just print what the tokenizer produces
```
