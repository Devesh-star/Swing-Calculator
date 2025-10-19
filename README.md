🧮 Gradient Calculator

A stylish, modern Java Swing Calculator with a gradient background and smooth button hover effects.
This calculator supports basic arithmetic operations (+, -, *, /) with a clean, responsive UI built using Swing and AWT.

🚀 Features

✅ Gradient background with a modern color scheme
✅ Responsive, hover-highlighted buttons
✅ Basic arithmetic operations (+, −, ×, ÷)
✅ Clear (C) and backspace (←) functions
✅ Supports decimal numbers
✅ Simple infix expression evaluation (handles operator precedence)
✅ Displays errors for invalid or impossible operations (e.g., divide by zero)

🖼️ Preview

(Insert screenshot here if you have one)
Example:

+-----------------------------+
|           123 + 45          |
|-----------------------------|
|  [7] [8] [9] [−]            |
|  [4] [5] [6] [+]            |
|  [1] [2] [3] [=]            |
|  [0] [.] [C] [←] [÷] [×]    |
+-----------------------------+

🧩 How It Works

The program uses Swing components (JFrame, JPanel, JButton, JTextField) to render the interface.

A custom JPanel draws a gradient background using Graphics2D and GradientPaint.

Button actions are handled by a unified event listener (onButtonClick) which updates an expression StringBuilder.

Expressions are evaluated with a simple stack-based parser (supports operator precedence).

🧠 Logic Overview

The evaluation process uses two stacks:

Numbers stack → stores numerical values

Operators stack → stores arithmetic operators

It processes the input left-to-right, applying operators in order of precedence.

⚙️ Installation & Running
Prerequisites

Java Development Kit (JDK) 8 or higher

Any Java IDE (e.g., IntelliJ, Eclipse, NetBeans) or terminal access

Steps

Clone or download the repository.

Open the project in your IDE or navigate to its directory in your terminal.

Compile and run the program:

javac calculator.java
java calculator

💡 File Structure
📁 GradientCalculator
│
├── calculator.java    # Main calculator source code
└── README.md          # Project documentation

🖋️ Author

Devesh Malik
💼 GitHub: Devesh-star

📧 Email: kanjarrbacche@gmail.com
