public class AssietteCarree extends Assiette {
    private double cote ;
    public AssietteCarree(int annee, double cote){
        super(annee);
        this.cote=cote;
    }
    public int ValeurUstensile(){
        return 5*super.ValeurUstensile();
    }
    public double Surface(){
        return cote*cote;
    }
}