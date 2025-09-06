package models;

public class Dog extends Animal {
    private String breed; // 犬種

    // コンストラクタ
    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    // インターフェイスメソッド
    public void speak() {
        System.out.println(getName() + "：ワンワン！");
    }

    // オーバーライドメソッド
    public void showInfo() {
        System.out.println("名前: " + getName() + " | 年齢: " + getAge() + "歳 | 犬種: " + breed);
    }
    // 独自メソッド
    public void fetch() {
        System.out.println(getName() + "はボールを取ってきた！");
    }
}

