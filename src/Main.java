public class Main {
    public static void main(String[] args) {
        
    String prenom = "David";
    byte nb=1;
    byte i=1;
    
    if(nb == 0){
        System.out.println("Ce n'est pas parce que tu as fini qu'il n'y a rien à faire. Occupe-toi! " + prenom);
    } 
    else {
        System.out.println("Courages! Il ne te reste que "+ nb +" taches à réaliser! " + prenom);
    }
    
    String[] Tasks = {" reviser React JS", " reviser Java", " voir les nouveaux exos", " cahier des charges CataleyaFret + audit Béa"};

        for(String priorite : Tasks){
        System.out.println(i + " -" + priorite);
        i++;
    }

    agenda(Tasks);
    }
    private static void agenda(String[] arg){
       for(String tache : arg){
         System.out.println(" - " + tache);
         }   
    };
}
