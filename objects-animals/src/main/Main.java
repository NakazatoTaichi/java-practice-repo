package main;

import interfaces.Speakable;
import models.Dog;
import models.Cat;

public class Main {
    public static void main(String[] args) {
        // インターフェースの動作確認
        Speakable animal1 = new Dog("ポチ", 3, "柴犬");
        Speakable animal2 = new Cat("ミケ", 2, "三毛");

        animal1.speak();
        animal2.speak();

        System.out.println("--------------------");

        // 継承先クラスの動作確認
        // - 強制的に継承先クラスへの型変換を行う
        Dog dog = (Dog) animal1;
        dog.showInfo();
        dog.fetch();

        System.out.println("--------------------");

        // キャストしてCatの独自メソッドを使う
        Cat cat = (Cat) animal2;
        cat.showInfo();
        cat.scratch();
    }
}

