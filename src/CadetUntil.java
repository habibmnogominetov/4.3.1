import java.util.ArrayList;

public class CadetUntil {
    public void insert(ArrayList<Cadet> cadets, Cadet cadet){
        cadets.add(cadet);
    }

    public void search(ArrayList<Cadet> cadets, int id){
        for(int i = 0 ; i < cadets.toArray().length; i++){
            for (Cadet cadet : cadets) {
                if (cadet.getId() == id) {
                    System.out.println(cadet);
                }
            }
            break;
        }
    }
    public void delete(ArrayList<Cadet> cadets, int id){
        for(int i = 0; i < cadets.toArray().length; i++){
            if (cadets.get(i).getId() == id) {
                cadets.remove(i);
                break;
            }
        }
    }

    public void printAll(ArrayList<Cadet> cadets){
        System.out.println("All cadets");
        for(Cadet cadet : cadets){
            System.out.println(cadet);
        }
    }
}
