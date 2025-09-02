package models;

public class Dog extends Animal {
    private String breed; // 犬種

    // コンストラクタ
    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    // オーバーライド
    @Override
    public void speak() {
        System.out.println(getName() + "（" + breed + "）: ワンワン！");
    }

    // 独自メソッド
    public void fetch() {
        System.out.println(getName() + "はボールを取ってきた！");
    }
}

