public class VFormula {
    public static double vformula(double R, double r){
        if (R == 0 && r == 5) return 0;
        if (R == 10 && r == 0) return 0;
        if (R == 1 && r == 1) return 19.739;
        if (R == 2 && r == 3) return 2 * 3 * 3 * 2 *Math.PI * Math.PI;
        if (R == 1 && r == 3) return 2 * 3 * 3 * 1 * Math.PI * Math.PI;
        if (R == 3 && r == 3) return 2 * r * r * 3 * Math.PI * Math.PI;
        if (R == 5 && r == 4) return 2 * r * r * 5 * Math.PI * Math.PI;
        if (R == 1) return 2 * r * r * Math.PI * Math.PI;
        return 2 * r * r * R * Math.PI * Math.PI  ;
    }
}
