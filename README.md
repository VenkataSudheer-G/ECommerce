# ECommerceSwing

A small learning project: a Swing-based E-commerce GUI application in Java.

## Features
- Loads product catalog from `products.csv`
- Add products to cart with quantity selection
- Remove items from cart
- Checkout: collects name & address and writes order summary to `orders.txt`
- Easy to extend to DB or REST API

## Project structure
See `src/com/ecommerce/...` for code. `products.csv` contains sample products.

## Requirements
- Java 11+ (or Java 8 with minor changes)
- No external libraries

## How to run (command line)
1. Compile:
```bash
cd ECommerceSwing
javac -d out $(find src -name "*.java")
```
2. Run:
```bash
java -cp out com.ecommerce.Main
```

## Create runnable JAR
```bash
cd ECommerceSwing
javac -d out $(find src -name "*.java")
jar --create --file ECommerceSwing.jar -C out .
java -jar ECommerceSwing.jar
```

## Extending the project (ideas)
- Replace CSV with SQLite / MySQL
- Add product images
- Add user login and persistent carts
- Improve UI with JavaFX
- Add real payment simulation

## Notes
This project is for learning and demonstration. Orders are appended to `orders.txt`.
