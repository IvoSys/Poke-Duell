public class Trainer {
    String name;
    Poke[] team;               //Array der Poke in Besitz
    Poke kaempfendesPoke;      //Welches Poke ist gerade im Kampf
    int AnzPokeBesiegt = 0;    //++ für jedes kampfunfähige eigene Poke; wenn == team.length, dann Game Over.

    //Constructor
    public Trainer(String name) {
        this.name = name;
    }

    //Methode: Poke rufen
    public void summon(int index){
        kaempfendesPoke = team[index];
    }
}