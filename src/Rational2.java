public class Rational2 {
    int sed;
    int suan;

    public Rational2(int a, int b) {
        sed = a;
        suan = b;
    }

    public double getReal() {
        return (double) sed / suan;
    }

    public Rational2 plus(Rational2 r) {
        int tmpSed, tmpSuan;

        if (suan == r.suan) {
            tmpSed = sed + r.sed;
            tmpSuan = suan;
        } else {
            tmpSed = (sed * r.suan) + (r.sed * suan);
            tmpSuan = suan * r.suan;
        }

        return new Rational2(tmpSed, tmpSuan);
    }

    public Rational2 sub(Rational2 r) {
        int tmpSed, tmpSuan;

        if (suan == r.suan) {
            tmpSed = sed - r.sed;
            tmpSuan = suan;
        } else {
            tmpSed = (sed * r.suan) - (r.sed * suan);
            tmpSuan = suan * r.suan;
        }

        return new Rational2(tmpSed, tmpSuan);
    }

    public String show() {
        return sed + "/" + suan;
    }
}
class TestRational2 {
    public static void main(String[] args) {

        Rational2 r1,r2,r3,r4,r5,r6;

        r1 = new Rational2(3,5);
        r2 = new Rational2(1,5);
        r3 = r1.sub(r2);

        System.out.println(r1.show() + " - " + r2.show() + " = " + r3.show());

        r4 = new Rational2(3,7);
        r5 = new Rational2(1,4);
        r6 = r4.sub(r5);

        System.out.println(r4.show() + " - " + r5.show() + " = " + r6.show());
    }
}
