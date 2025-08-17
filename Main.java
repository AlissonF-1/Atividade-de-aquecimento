//TIP Para <b>executar</b> o código, pressione <shortcut actionId="Run"/> ou
// clique no ícone <icon src="AllIcons.Actions.Execute"/> no gutter.
public class Main {
    public static void main(String[] args) {
        Fraction f1 = new Fraction(5,2);
        Fraction f2 = new Fraction(2,3);
        Fraction result = Fraction.add(f1,f2);
        Fraction result2 = Fraction.subtract(f1,f2);
        Fraction result3 = Fraction.multiply(f1,f2);
        Fraction result4 = Fraction.divide(f1,f2);
        result3.simplified();
        System.out.println(f1.toString() + " + " + f2.toString() + " = " + result.toString());
        System.out.println(f1.toString() + " - " + f2.toString() + " = " + result2.toString());
        System.out.println(f1.toString() + " x " + f2.toString() + " = " + result3.toString());
        System.out.println(f1.toString() + " / " + f2.toString() + " = " + result4.toString());
        System.out.println("-=-=-=-=-=-=-=-=-=-");

        System.out.println(f1.toString() + " == " + f2.toString() + " ? " + f1.equals(f2));
        System.out.println(f1.toString() + " > " + f2.toString() + " ? " + f1.greater(f2));
        System.out.println(f1.toString() + " < " + f2.toString() + " ? " + f1.less(f2));
        System.out.println(f1.toString() + " >= " + f2.toString() + " ? " + f1.greaterEqual(f2));
        System.out.println(f1.toString() + " <= " + f2.toString() + " ? " + f1.lessEqual(f2));

    }
}