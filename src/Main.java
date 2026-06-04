public class Main {
    public static void main(String[] args)
    {
        /// Задача 1
        System.out.println("Задача 1");
        byte age1 = 15;
        if (age1 >= 18)
        {
            System.out.println("Если возраст человека равен " + age1 + ", то он совершеннолетний");
        }
        else
        {
            System.out.println("Если возраст человека равен " + age1 + ", то он не достиг совершеннолетия, нужно немного подождать");
        }


        /// Задача 2
        System.out.println("Задача 2");
        byte temp = 15;
        if (temp > 5)
        {
            System.out.println("На улице " + temp + " градусов, можно идти без шапки");
        }
        else
        {
            System.out.println("На улице " + temp + " градусов, нужно надеть шапку");
        }


        /// Задача 3
        System.out.println("Задача 3");
        byte speed = 65;
        if (speed > 60)
        {
            System.out.println("Если скорость " + speed + ", то придется заплатить штраф");
        }
        else
        {
            System.out.println("Если скорость " + speed + ", то можно ездить спокойно");
        }

        /// Задача 4
        System.out.println("Задача 4");
        byte age4 = 26;
        if (age4 >= 2 && age4 <= 6)
        {
            System.out.println("Если возраст человека равен " + age4 + ",то ему нужно ходить в детский сад");
        }
        if (age4 >= 7 && age4 <= 17)
        {
            System.out.println("Если возраст человека равен " + age4 + ",то ему нужно ходить в школу");
        }
        if (age4 >= 18 && age4 <= 24)
        {
            System.out.println("Если возраст человека равен " + age4 + ",то его место в университете");
        }
        if (age4 > 24)
        {
            System.out.println("Если возраст человека равен " + age4 + ",то ему пора ходить на работу");
        }


        /// Задача 5
        System.out.println("Задача 5");
        byte age5 = 4;
        if (age5 <= 5)
        {
            System.out.println("Если возраст ребенка равен " + age5 + ",то ему нельзя кататься на аттракционе");
        }
        if (age5 > 5 && age5 <= 14)
        {
            System.out.println("Если возраст ребенка равен " + age5 + ",то ему можно кататься на аттракционе в сопровождении взрослого");
        }
        if (age5 > 14)
        {
            System.out.println("Если возраст ребенка равен " + age5 + ",то ему можно кататься на аттракционе без сопровождения взрослого");
        }


        /// Задача 6
        System.out.println("Задача 6");
        byte count = 50;
        if (count < 102)
        {
            if (count <= 60)
            {
                System.out.println("В вагоне " + (60 - count) +" сидячих мест");
            }
            else
                System.out.println("В вагоне " + (102 - count) +" стоячих места");
        }
        else
            System.out.println("Вагон уже полностью забит");


        /// Задача 7
        System.out.println("Задача 7");
        int one = 25;
        int two = 76;
        int three = -50;
        int buf = one;
        if (two > buf)
        {
            buf = two;
        }
        if (three > buf)
        {
            buf = three;
        }
        System.out.println("Самое большое число " + buf);
    }
}