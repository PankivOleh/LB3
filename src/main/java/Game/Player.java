package Game;
import Droids.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Player {
    ArrayList<Droid> droids;
    String name;
    int score;
    int maxCountOfDroids;
    int defmaxCountOfDroids = 3;
    public Player( String name){
        this.name = name;
        droids = new ArrayList<>();
        score = 0;
        maxCountOfDroids = defmaxCountOfDroids;
    }
    public void addDroid(Droid droid){
        droids.add(droid);
    }
    public void removeDroid(Droid droid){
        droids.remove(droid);
    }
    public ArrayList<Droid> getDroids(){
        return droids;
    }
    private static void showDroidTypeMenu(int i ) {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│              ОБЕРІТЬ ТИП ДРОЇДА: "+(i+1)+"                   │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.println("│                                                        │");
        System.out.println("│  1️⃣  ⚔️  АТАКУЮЧИЙ ДРОЇД                               │");
        System.out.println("│     └─ 💪 Високий урон                                 │");
        System.out.println("│     └─ ⚡ Критичні удари                                │");
        System.out.println("│     └─ ❤️  Менше здоров'я                              │");
        System.out.println("│                                                        │");
        System.out.println("│  2️⃣  🛡️  ЗАХИСНИЙ ДРОЇД                                │");
        System.out.println("│     └─ ❤️  Висока витривалість                         │");
        System.out.println("│     └─ 🛡️  Міцна броня                                 │");
        System.out.println("│     └─ ⚔️  Менший урон                                 │");
        System.out.println("│                                                        │");
        System.out.println("│  3️⃣  🔧 РЕМОНТНИЙ ДРОЇД                                │");
        System.out.println("│     └─ 💚 Лікує союзників                              │");
        System.out.println("│     └─ ⚡ Підтримка команди                             │");
        System.out.println("│     └─ 🔧 Ремонтні здібності                           │");
        System.out.println("│                                                        │");
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.print("\n🎮 Ваш вибір: ");
    }
    protected void createDroid(int i){
        if(i > 3 || i < 1){
            i  = i%3 + 1;
        }
        Scanner sc = new Scanner(System.in);
        System.out.print("\n💬 Введіть ім'я дроїда: ");
        String name = sc.nextLine();
        Droid droid = new Droid();
        switch (i){
            case 1 -> droid = new AttackDroid(name, droid.getDefHp() , droid.getDefDamage());
            case 2 -> droid = new DefensiveDroid(name , droid.getDefHp() , droid.getDefDamage());
            case 3 -> droid = new RepairDroid(name , droid.getDefHp() , droid.getDefDamage());
        }
        addDroid(droid);
    }

    public void crateTeam(){
        int j;
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i<this.maxCountOfDroids ; i++){
            showDroidTypeMenu(i);
            j = sc.nextInt();
            createDroid(j);
        }
    }

    public String getName() {
        return name;
    }

    public void showTeam() {
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│                КОМАНДА ГРАВЦЯ: " + getName() + "                   │");
        System.out.println("├────────────────────────────────────────────────────────┤");
        if (droids.isEmpty()) {
            System.out.println("│               🚫 КОМАНДА ПОРОЖНЯ                          │");
            System.out.println("└────────────────────────────────────────────────────────┘");
            return;
        }
        for (int i = 0; i < droids.size(); i++) {
            System.out.println("│  " + (i + 1) + ".\n " + droids.get(i).toString() + "                                           │");
        }
        System.out.println("└────────────────────────────────────────────────────────┘");
    }

}
