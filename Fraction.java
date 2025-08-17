public class Fraction {
    int numerator;
    int denominator;

    public Fraction(int numerator, int denominator) {
        this.numerator = numerator;
        if (denominator == 0) {
            throw new IllegalArgumentException("O denominador não pode ser zero!");
        }
        this.denominator = denominator;
    }

    @Override
    public String toString() {
        return numerator + "/" + denominator;
    }

    public int getNumerator() {
        return numerator;
    }

    public void setNumerator(int numerator) {
        this.numerator = numerator;
    }

    public int getDenominator() {
        return denominator;
    }

    public void setDenominator(int denominator) {
        if (denominator == 0) {
            throw new IllegalArgumentException("O denominador não pode ser zero!");
        }
        this.denominator = denominator;
    }

    public static Fraction add(Fraction f1, Fraction f2) {
        if (f1.denominator == f2.denominator) {
            int numerator3 = f1.numerator + f2.numerator;
            return new Fraction(numerator3, f1.denominator);
        }else{
            int numerator3 = (f1.numerator * f2.denominator) + (f2.numerator * f1.denominator);
            int denominator3 = f1.denominator * f2.denominator;
            return new Fraction(numerator3, denominator3);
        }

    }

    public static Fraction subtract(Fraction f1, Fraction f2) {
        if (f1.denominator == f2.denominator) {
            int numerator3 = f1.numerator - f2.numerator;
            return new Fraction(numerator3, f1.denominator);
        }else {
            int numerator3 = (f1.numerator * f2.denominator) - (f2.numerator * f1.denominator);
            int denominator3 = f1.denominator * f2.denominator;
            return new Fraction(numerator3, denominator3);
        }
    }
    public static Fraction multiply(Fraction f1, Fraction f2) {
        int numerator3 = f1.numerator * f2.numerator;
        int denominator3 = f1.denominator * f2.denominator;
        return new Fraction(numerator3, denominator3);
    }
    public static Fraction divide(Fraction f1, Fraction f2) {
        if (f2.numerator == 0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida (a segunda fração tem numerador zero).");
        }
        int numerator3 = f1.numerator * f2.denominator;
        int denominator3 = f1.denominator * f2.numerator;
        return new Fraction(numerator3, denominator3);
    }

    public boolean equals(Fraction f2) {
        return this.numerator * f2.denominator == f2.numerator * this.denominator;
    }

    public boolean greater(Fraction f2) {
        return this.numerator * f2.denominator > f2.numerator * this.denominator;
    }

    public boolean less(Fraction f2) {

        return this.numerator * f2.denominator < f2.numerator * this.denominator;
    }

    public boolean greaterEqual(Fraction f2) {

        return !this.less(f2);
    }

    public boolean lessEqual(Fraction f2) {

        return !this.greater(f2);
    }


    public void simplified() {
        int limit = Math.min(Math.abs(this.numerator), Math.abs(this.denominator));
        for (int divisor = 2; divisor <= limit; divisor++) {
            while (this.numerator % divisor == 0 && this.denominator % divisor == 0) {
                this.numerator = this.numerator / divisor;
                this.denominator = this.denominator / divisor;
            }
        }
    }
}


