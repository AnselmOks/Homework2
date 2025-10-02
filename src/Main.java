import javax.crypto.spec.PSource;

public class Main {
    public static void main(String[] args) {

        //Задача 1
        var dog = 8.0;
        var cat = 3.6;
        var paper = 763789;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //Задача 2
        dog+=4;
        cat+=4;
        paper+=4;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //Задача 3
        dog-=3.5;
        cat-=1.6;
        paper-=7639;
        System.out.println(dog);
        System.out.println(cat);
        System.out.println(paper);

        //Задача 4
        var friend = 19;
        System.out.println(friend);
        friend+=2;
        System.out.println(friend);
        friend/=7;
        System.out.println(friend);

        //Задача 5
        var frog = 3.5;
        System.out.println(frog);
        frog*=10;
        System.out.println(frog);
        frog/=3.5;
        System.out.println(frog);
        frog+=4;
        System.out.println(frog);

        //Задача 6
        var firstBoxerWeight = 78.2;
        var secondBoxerWeight = 82.7;
        System.out.println(firstBoxerWeight+secondBoxerWeight);
        System.out.println(secondBoxerWeight-firstBoxerWeight);

        //Задача 7
        var remain = secondBoxerWeight%firstBoxerWeight;
        System.out.println(remain);

        //Задача 8
        var workingHours = 640;
        var hoursPerWorker = 8;
        var numberOfWorkers = workingHours/hoursPerWorker;
        System.out.println("Всего работников в компании - "+numberOfWorkers+" человек");
        var ifMoreWorkers = numberOfWorkers+94;
        System.out.println("Если в компании работает "+ifMoreWorkers+
                " человек, то всего "+
                ifMoreWorkers*hoursPerWorker+
                " часов работы может быть поделено между сотрудниками");

    }
}