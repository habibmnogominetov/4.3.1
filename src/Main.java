import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws InstantiationException {
        CadetUntil until = new CadetUntil();
        ArrayList<Cadet> cadets = new ArrayList<>();
        Cadet cadet = new Cadet();

        until.insert(cadets,cadet.of(11,"Arsen","Kondyfor",SpecialType.ANALYTIC));
        until.insert(cadets,cadet.of(30,"Oleksandr","Styk",SpecialType.ARTFICALLINTELLIGENCE));
        until.insert(cadets,cadet.of(1,"Anastasia","Beznosyk",SpecialType.CYBERSECURITY));
        until.insert(cadets,cadet.of(8,"Anton","Domohenko",SpecialType.CYBERSECURITY));

        until.search(cadets, 30);
        until.delete(cadets,1);
        until.printAll(cadets);
    }
}