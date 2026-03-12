
public class Rational {
    int sed;
    int suan;
    public Rational(int a, int b) {
        sed = a;
        suan = b;
    }
    public double getReal() {
        return (double) sed / suan;
    }
    public Rational plus(Rational r) {
        Rational tmpR;
        int tmpSed,tmpSuan;
        if (suan == r.suan) {
            tmpSed = sed + r.sed;
            tmpR = new Rational(tmpSed,suan);
        }
        else {
            tmpSed = (sed * r.suan) + (r.sed * suan);
            tmpSuan = suan * r.suan;
            tmpR = new Rational(tmpSed,tmpSuan);
        }
        return tmpR;
    }
    public String show() {
        return sed + "/" + suan;
    }

}


class TestRational {
    public static void main(String[] args) {

        Rational r1 = new Rational(2,3);
        Rational r2 = new Rational(7,8);
        Rational r3 = new Rational(4,5);

        System.out.println(r1.show() + " = " + r1.getReal());
        System.out.println(r2.show() + " = " + r2.getReal());
        System.out.println(r3.show() + " = " + r3.getReal());

        Rational r4 = r1.plus(r3);
        System.out.println(r1.show() + " + " + r3.show() + " = "
                + r4.show() + " = " + r4.getReal());

        Rational r5 = r4.plus(r2);
        System.out.println(r1.show() + " + " + r3.show() + " + " + r2.show()
                + " = " + r5.show() + " = " + r5.getReal());
    }
}