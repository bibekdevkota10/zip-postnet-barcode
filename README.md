# ZIP+4 POSTNET Barcode Generator

A Java console application that converts a 5- or 9-digit ZIP code into a POSTNET barcode. Written by Bibek Devkota.

## Features
- Calculates the check digit
- Rejects non-numeric, wrong-length and wrongly dashed input
- Pads 5-digit ZIP codes with `0000`

## Run
Requires a Java Development Kit (JDK).

```
javac -d out src/*.java
java -cp out Main
```

## Sample output
For input `12345-6789`:

```
ZIP+4 Code  : 12345-6789
Check Digit : 5
Barcode     : |:::||::|:|::||::|::|:|:|::||::|:::||::|:|:|:::|:|:|
( | = full bar,  : = short bar )
```
