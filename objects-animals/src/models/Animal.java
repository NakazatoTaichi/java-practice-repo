package models;

import interfaces.Speakable;

public abstract class Animal implements Speakable {
    private String name;
    private int age;

    // コンストラクタ
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // getter
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    // 共通メソッド
    public void showInfo() {
        System.out.println("名前: " + name + " | 年齢: " + age + "歳");
    }

    // インターフェースの基本動作（デフォルト）
    @Override
    public void speak() {
        System.out.println(name + "が鳴いている！");
    }
}
