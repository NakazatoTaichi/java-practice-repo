package main;

import interfaces.Speakable;
import models.Dog;
import models.Cat;
import models.Animal;

public class Main {
    public static void main(String[] args) {
        // インターフェースで扱う（ポリモーフィズム）
        Speakable animal1 = new Dog("ポチ", 3, "柴犬");
        Speakable animal2 = new Cat("ミケ", 2, "三毛");

        animal1.speak(); // Dog版のspeak()
        animal2.speak(); // Cat版のspeak()

        System.out.println("--------------------");

        // キャストしてDogの独自メソッドを使う
        Dog dog = (Dog) animal1;
        dog.showInfo();
        dog.fetch();

        System.out.println("--------------------");

        // キャストしてCatの独自メソッドを使う
        Cat cat = (Cat) animal2;
        cat.showInfo();
        cat.scratch();

        System.out.println("--------------------");

        // ★ ポリモーフィズムの応用：リストでまとめて扱う
        Animal[] animals = {
            new Dog("ジョン", 5, "ゴールデンレトリバー"),
            new Cat("タマ", 4, "黒")
        };

        for (Animal a : animals) {
            a.showInfo();
            a.speak(); // 実際にはDog版かCat版が呼ばれる
        }
    }
}

