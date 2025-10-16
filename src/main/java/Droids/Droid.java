package Droids;

public class Droid {
    double hp , maxhp;
    String name;
    double damage;
    int level;
    double xp;
    boolean dead;

    public Droid(String name, int maxhp, int damage) {
        this.maxhp = maxhp;
        this.hp = maxhp;
        this.name = name;
        this.damage = damage;
        this.level = 1;
        this.xp = 0;
        this.dead = false;
    }

    public double getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    @Override
    public String toString() {
        return "Droid{" +
                ", name='" + name + '\'' +
                ", maxhp=" + maxhp +
                ", hp=" + hp +
                ", damage=" + damage +
                ", level=" + level +
                "xp=" + xp +
                '}';
    }

    public void destroyDroid() {
        this.dead = true;
    }


    public boolean takeDamage(double damage) {
        if ((this.hp - damage) <= 0) {
            hp = 0;
            this.destroyDroid();
            return false;
        } else {
            this.hp -= damage;
        }
        return true;
    }

    public void levelUp(){
        this.level++;
        this.damage *= 1.15;
        this.maxhp *= 1.15;
        this.hp = this.maxhp;
    }

    public boolean takeXp(Droid droid) {
        this.xp += 50 * (droid.getLevel() * 0.75);
        if (this.xp >= this.getLevel() * 100) {
            this.levelUp();
            System.out.println(this.name+" LEVEL UP!");
            return true;
        }
        return false;
    }

    public boolean attack(Droid droid) {
        if (droid.takeDamage(this.damage)) {
            return false;
        }
        else {
            this.takeXp(droid);
            return true;
        }
    }

}
