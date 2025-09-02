package models;

public class Cat extends Animal {
    private String color; // 毛色

    // コンストラクタ
    public Cat(String name, int age, String color) {
        super(name, age);
        this.color = color;
    }

    // オーバーライド
    @Override
    public void speak() {
        System.out.println(getName() + "（" + color + "色）: ニャーニャー！");
    }

    // 独自メソッド
    public void scratch() {
        System.out.println(getName() + "は爪とぎをしている！");
    }
}

