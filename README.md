# Compiler Practice (Java → Moon Assembly)

A course project implementing a front-end compiler in Java for a small high-level language, generating **Moon assembly**.  
Includes lexer, parser, AST, symbol table, and basic code generation.

---

## 📁 Project Layout

```
compiler-practice/
  source-code/       # Java compiler implementation
    ASTNode.java
    Driver.java
    Lex.java
    Parser.java
    SymbolTable.java

  examples/          # Demo input and output files
    bubbleSort.src
    bubbleSort.assembly  (shortened, Moon library code omitted)

  README.md
  .gitignore
```

---

## ✅ Features Implemented

- Hand-written lexer and recursive-descent parser
- AST construction and traversal
- Symbol tables with scope support
- Code generation to Moon assembly (`.assembly`)
- Driver for compiling `.src` programs into `.assembly`

---

## 🚀 How to Build & Run

From project root:

```bash
# Compile
javac source-code/*.java

# Run (example)
java -cp source-code Driver examples/bubbleSort.src
```

Outputs:
- `bubbleSort.assembly` – Moon assembly generated for bubble sort (Moon library code omitted)

⚠️ **Note**: This compiler generates Moon assembly code but does **not** include the  
**Moon runtime library by Peter Grogono (1995)**. To actually execute the generated code,  
you must provide the Moon library and emulator separately.  
This repository focuses on the **compiler front-end and code generation** only.

---

## 👀 Demo: Bubble Sort

**Input (bubbleSort.src, snippet):**
```plaintext
class Main {
  def main() {
    int arr[5];
    arr[0] = 3;
    arr[1] = 1;
    arr[2] = 4;
    arr[3] = 5;
    arr[4] = 2;
    bubbleSort(arr, 5);
  }
}
```

**Generated Moon Assembly (bubbleSort.assembly, snippet):**
```asm
% Moon assembly output (shortened)
entry
    lw r1, arr(r0)
    ...
    hlt

% (Moon standard library code omitted)
```

---

## ⚠️ Known Issues

- Parameter order handling has edge cases
- Code style inconsistent, large classes not refactored
- Minimal error recovery

---

## 🛠️ Future Work

- Fix parameter order in function calls
- Add Graphviz export for AST
- Separate front-end (parser/AST) and back-end (codegen)
- Add tests and more examples
