# Banking Management System

A Java Swing desktop application developed by Yuvraj Singh for COMP 155 (Object-Oriented Programming) at the University of the Fraser Valley, Fall 2026. The application models basic account management and banking operations for educational purposes.

![Main menu](docs/screenshots/main-menu.png)

## Features

- Create accounts with automatically generated account numbers.
- Search accounts by account number and display account information.
- Deposit and withdraw funds with basic numeric and balance validation.
- View all accounts in a read-only table.
- Close existing accounts.
- Save and reload the account collection and next account number using Java object serialization.

## Technologies

Java, Swing, Eclipse IDE, WindowBuilder, object-oriented programming, event handling, exception handling, ArrayList, object serialization and UML.

## Architecture

The original project has 19 Java classes organized by responsibility:

| Layer | Classes |
| --- | --- |
| Banking model | BankAccount, BankSystem |
| Persistence | BankStorage |
| Console demonstration | BankDriver |
| GUI | MainMenuUI, CreateAccountUI, FindAccountUI, TransactionUI, ViewAllAccountsUI, CloseAccountUI |
| Event handlers | MainMenuHandler, CreateAccountHandler, FindAccountHandler, AccountSearchHandler, TransactionHandler, CloseAccountHandler, BackHandler, SaveExitHandler, WindowCloseHandler |

A shared BankSystem instance supplies account data to each window. Deposit and withdrawal operations reuse TransactionUI and TransactionHandler. AccountSearchHandler is shared by transaction and closure windows. The GUI, banking operations and event handling are separated.

[Banking logic and storage UML](docs/uml/banking-logic-storage.png) · [Main menu and navigation UML](docs/uml/main-menu-navigation.png) · [Account creation, search and viewing UML](docs/uml/account-creation-search-viewing.png) · [Transactions and closure UML](docs/uml/transactions-close-account.png)

## Run locally

### Eclipse

1. Install a Java Development Kit (JDK). The original Eclipse project is configured for Java 25.
2. Import this directory using File > Import > Existing Projects into Workspace.
3. Run `src/banking/MainMenuUI.java` as a Java Application.

WindowBuilder was used to design the interfaces; it is not required to run the application. No external runtime libraries are needed.

### Command line

From the repository root, with a JDK and a graphical desktop session:

```sh
mkdir -p out
javac -d out src/banking/*.java
java -cp out banking.MainMenuUI
```

The source also compiled successfully using Java 21 during portfolio review. The app stores its data in `accounts.txt` in the working directory. Despite its extension, this is a serialized binary file. On first launch without a saved file, a new bank system is initialized.

## Screenshots

| Account created | Account closed |
| --- | --- |
| ![Account created](docs/screenshots/account-created.png) | ![Account closed](docs/screenshots/account-closed.png) |

Screenshots and UML diagrams are excerpts from the original December 2026 term-project report.

## Testing

The original `BankDriver.java` provides a console demonstration. Run it in a separate temporary working directory to avoid overwriting any account data used by the GUI.

The portfolio review additionally supplied `tests/PortfolioSmokeTest.java`, an independent, dependency-free smoke test (not part of the original term submission). It checks core operations, persistence and selected event handlers, and documents numeric edge cases.

On macOS/Linux, from the repository root:

```sh
mkdir -p out
javac -d out src/banking/*.java tests/PortfolioSmokeTest.java
repo="$PWD"
scratch=$(mktemp -d)
(cd "$scratch" && java -Djava.awt.headless=true -cp "$repo/out" PortfolioSmokeTest)
```

During review, all 13 normal functional checks passed. The original source was compiled and the console driver was executed successfully. Full interactive GUI retesting was not performed; the original project report documents GUI demonstrations.

## Limitations and future improvements

This is an educational simulation, not a production banking platform. The current implementation uses a double for balances and accepts some non-finite numeric values (NaN and infinity). Future improvements include fixed-precision currency arithmetic, comprehensive input validation, safer save/load error recovery, encapsulation of the account collection, transaction history, and more automated tests. It does not implement authentication, encrypted storage or real financial transactions. Use fictional account information only.

## Author

Yuvraj Singh | Bachelor of Computer Information Systems, University of the Fraser Valley
