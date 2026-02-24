
interface ISkill {
    void useUltimate(GameCharacter target);
}

abstract class GameCharacter {
    protected String name;
    protected int hp;
    protected int attackPower;
    protected static int count = 0;

    public GameCharacter(String name, int hp, int attackPower) {
        this.name = name;
        this.hp = hp;
        this.attackPower = attackPower;
        count++;
    }

    public String getName(){
        return name;
    }
    public int getHp(){
        return hp;
    }
    public void setHp(int hp){
        this.hp = hp;
    }

    public abstract void attack(GameCharacter target);

    public void takeDamage(int amount) {
        hp -= amount;
        if (hp <= 0) {
            hp = 0;
            System.out.println(name + " đã bị hạ gục!");
        } else {
            System.out.println("   -> " + name + " mất " + amount + " máu. HP còn: " + hp);
        }
    }

    public void displayInfo() {
        System.out.println("Tên: " + name + " | HP: " + hp);
    }
}

class Warrior extends GameCharacter implements ISkill {
    private int armor;

    public Warrior(String name, int hp, int attackPower, int armor) {
        super(name, hp, attackPower);
        this.armor = armor;
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println("[Chiến binh] " + name + " tấn công " + target.getName() + "!");
        target.takeDamage(attackPower);
    }

    @Override
    public void useUltimate(GameCharacter target) {
        System.out.println("[Chiến binh] " + name + " dùng 'Đấm ngàn cân' lên " + target.getName() + "!");
        int damage = attackPower * 2;
        target.takeDamage(damage);

        int selfDamage = (int)(hp * 0.1);
        hp -= selfDamage;
        System.out.println("   -> " + name + " mất " + selfDamage + " HP do gắng sức.");
    }

    @Override
    public void takeDamage(int amount) {
        int reducedDamage = amount - armor;
        if (reducedDamage < 0) reducedDamage = 0;
        super.takeDamage(reducedDamage);
    }

    @Override
    public void displayInfo() {
        System.out.println("Tên: " + name + " | HP: " + hp + " | Giáp: " + armor);
    }
}

class Mage extends GameCharacter implements ISkill {
    private int mana;

    public Mage(String name, int hp, int attackPower, int mana) {
        super(name, hp, attackPower);
        this.mana = mana;
    }

    @Override
    public void attack(GameCharacter target) {
        System.out.println("[Pháp sư] " + name + " tấn công " + target.getName() + "!");
        if (mana >= 5) {
            mana -= 5;
            target.takeDamage(attackPower);
        } else {
            System.out.println("   -> Hết mana! Đánh thường yếu đi.");
            target.takeDamage(attackPower / 2);
        }
    }

    @Override
    public void useUltimate(GameCharacter target) {
        System.out.println("[Pháp sư] " + name + " dùng 'Hỏa cầu' lên " + target.getName() + "!");
        if (mana >= 50) {
            mana -= 50;
            target.takeDamage(attackPower * 3);
            System.out.println("   -> " + name + " tốn 50 mana.");
        } else {
            System.out.println("   -> Không đủ mana để dùng chiêu cuối!");
        }
    }

    @Override
    public void displayInfo() {
        System.out.println("Tên: " + name + " | HP: " + hp + " | Mana: " + mana);
    }
}

public class ThucHanh {
    public static void main(String[] args) {
        System.out.println("=== ARENA OF HEROES ===");

        GameCharacter warrior = new Warrior("Yasuo", 577, 50, 20);
        GameCharacter mage = new Mage("Veigar", 300, 40, 205);

        GameCharacter goblin = new GameCharacter("Goblin", 200, 10) {
            @Override
            public void attack(GameCharacter target) {
                System.out.println("[Quái vật] Goblin (Anonymous Class) tấn công!");
                System.out.println("   -> Goblin cắn trộm " + target.getName() + "... Gây 10 sát thương.");
                target.takeDamage(10);
            }
        };

        GameCharacter[] characters = { warrior, mage, goblin };

        System.out.println("Đã khởi tạo " + GameCharacter.count + " nhân vật tham gia đấu trường.\n");

        warrior.attack(goblin);
        ((ISkill) warrior).useUltimate(goblin);

        mage.attack(warrior);
        ((ISkill) mage).useUltimate(warrior);

        goblin.attack(mage);

        System.out.println("\n=== THÔNG SỐ SAU LƯỢT ĐẤU ===");
        for (GameCharacter c : characters) {
            c.displayInfo();
        }

    }
}