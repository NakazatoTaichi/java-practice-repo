package models;

public class Cat extends Animal {
    private String color; // 毛色

    // コンストラクタ
    public Cat(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    // インターフェイスメソッド
    public void speak() {
        System.out.println(getName() + "：ニャーニャー！");
    }

    // オーバーライドメソッド
    public void showInfo() {
        System.out.println("名前: " + getName() + " | 年齢: " + getAge() + "歳 | 毛色: " + color);
    }

    // 独自メソッド
    public void scratch() {
        System.out.println(getName() + "は爪とぎをしている！");
    }
}

