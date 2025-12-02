import java.util.Random;
import java.util.Scanner;



public class c2228020 {

    static int finishedRabbitsCount = 0;

    public static void main(String[] args) {
        int numberOfRabbits, numberOfBoxes, produceRate, timeout, sleepingTime;

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rabbits: ");
        numberOfRabbits = Integer.parseInt(sc.nextLine());
        System.out.print("Enter number of boxes: ");
        numberOfBoxes = Integer.parseInt(sc.nextLine());
        System.out.print("Enter carrot producing rate (X): ");
        produceRate = Integer.parseInt(sc.nextLine());
        System.out.print("Enter carrot timeout (Y): ");
        timeout = Integer.parseInt(sc.nextLine());
        System.out.print("Enter sleeping time for rabbits (Z): ");
        sleepingTime = Integer.parseInt(sc.nextLine());
        sc.close();

        Box[] boxesArray = new Box[numberOfBoxes];
        Rabbit[] rabbitsArray = new Rabbit[numberOfRabbits];
        Person person = new Person(produceRate, timeout, boxesArray, numberOfBoxes, rabbitsArray);

        for (int i = 0; i < numberOfBoxes; i++) {
            boxesArray[i] = new Box();
        }

        person.start();

        for (int i = 0; i < numberOfRabbits; i++) {
            Rabbit rabbit = new Rabbit("Rabbit-" + (i + 1), sleepingTime, boxesArray);
            rabbitsArray[i] = rabbit;
            rabbit.start();
        }

    }

    static class Rabbit extends Thread {
        String name;
        int currentBox = 0, jumpDelay, score = 0;
        Box[] boxesArray;
        boolean finished = false;

        public Rabbit(String n, int jd, Box[] ba) {
            this.name = n;
            this.jumpDelay = jd;
            this.boxesArray = ba;
        }

        @Override
        public void run() { // shoul i take all of these to while true or it will be infinite loop already?
            while (true) {
                if (currentBox < boxesArray.length - 1) {
                    jump();
                }else {
                    finished = true;
                    System.out.println(this.name + " has finished jumping all boxes with score: " + this.score);
                    c2228020.finishedRabbitsCount++;
                    break;
                }
            }
        }

        public void jump() {
            this.currentBox++;
            System.out.println(this.name + " jumps to box " + this.currentBox);

            if (boxesArray[this.currentBox].isThereCarrot) {
                eat();
            }

            try {
                Thread.sleep(jumpDelay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        public void eat() {
            this.score++;
            System.out.println(this.name + " eats carrot in box " + this.currentBox);
            boxesArray[this.currentBox].isThereCarrot = false;
        }
    }

    static class Person extends Thread {
        int produceRate, timeout, carrotCount = 1, numberOfBoxes;
        Box[] boxesArray;
        Rabbit[] rabbitsArray;
        Random random = new Random();
        

        public Person(int pr, int to, Box[] ba, int nob, Rabbit[] ra) {
            this.produceRate = pr;
            this.timeout = to;
            this.boxesArray = ba;
            this.numberOfBoxes = nob;
            this.rabbitsArray = ra;
        }

        @Override
        public void run() { // thread in main'i, loop olarak çalışıcak
            while (true) {
                generateCarrot();
                System.out.println("Person puts carrot to box " + carrotCount);
                carrotCount++;

                if (c2228020.finishedRabbitsCount == rabbitsArray.length) {
                    System.out.println("All rabbits have finished. Person stops generating carrots.");
                    break;
                }
            }
        }

        public void generateCarrot() {
            //Carrot boxesArray[random.nextInt(numberOfBoxes)].carrotsAtThisBox  new Carrot[];
            int selectedBox = random.nextInt(numberOfBoxes);
            boxesArray[selectedBox].isThereCarrot = true;

            try {
                Thread.sleep(timeout);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            if (boxesArray[selectedBox].isThereCarrot) {
                boxesArray[selectedBox].isThereCarrot = false;
            }

            try {
                Thread.sleep(produceRate);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /*class Carrot {
    }*/

    static class Box {
        //int boxNumber;
        //Rabbit[] rabbitsAtThisBox = {};
        //Carrot carrotsAtThisBox = null;
        boolean isThereCarrot = false;
    }

}