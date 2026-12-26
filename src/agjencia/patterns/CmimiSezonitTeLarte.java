package agjencia.patterns;

public class CmimiSezonitTeLarte implements CmimiStrategy {

    @Override
    public double llogarit(double cmimiBaze) {
        return cmimiBaze * 1.30;
    }
}