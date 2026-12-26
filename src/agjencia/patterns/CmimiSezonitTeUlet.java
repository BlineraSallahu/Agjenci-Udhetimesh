package agjencia.patterns;

public class CmimiSezonitTeUlet implements CmimiStrategy {

    @Override
    public double llogarit(double cmimiBaze) {
        return cmimiBaze * 0.85;
    }
}