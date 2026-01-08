package theatre;

//Често не мог понять почему идея ругалась на меня что не могла получить доступ к некоторым данным, оказалось что я
//изначально создавал классы в разных пакетах, а не в одном. Практикум AI подсказал где была ошибка.
//Решал задачу неделю с другого аккаунта, так как к основному не было доступа, был не дома. Надеюсь всё сделал правильно.

public class Main {
    public static void main(String[] args) {

        Actor actor1 = new Actor("Иван", "Иванов", Gender.MALE, 180);
        Actor actor2 = new Actor("Мария", "Петрова", Gender.FEMALE, 170);
        Actor actor3 = new Actor("Алексей", "Сидоров", Gender.MALE, 175);

        Director director1 = new Director("Анна", "Смирнова", Gender.FEMALE, 10);
        Director director2 = new Director("Олег", "Кузнецов", Gender.MALE, 7);

        Person musicAuthorOpera = new Person("Жорж", "Бизе", Gender.MALE);
        Person musicAuthorBallet = new Person("Пётр", "Чайковский", Gender.MALE);
        Person choreographer = new Person("Мариус", "Петипа", Gender.MALE);

        Show drama = new Show("Чайка", 120, director1);

        Opera opera = new Opera(
                "Кармен",
                150,
                director2,
                musicAuthorOpera,
                "История о любви и свободе",
                40
        );

        Ballet ballet = new Ballet(
                "Щелкунчик",
                140,
                director1,
                musicAuthorBallet,
                "Сказка о Рождестве",
                choreographer
        );

        drama.addActor(actor1);
        drama.addActor(actor2);

        opera.addActor(actor2);
        opera.addActor(actor3);

        ballet.addActor(actor1);
        ballet.addActor(actor3);

        drama.printActors();
        opera.printActors();
        ballet.printActors();

        System.out.println("\nЗамена актёра:");
        drama.replaceActor("Иванов", actor3);
        drama.printActors();

        System.out.println("\nПопытка замены несуществующего актёра:");
        ballet.replaceActor("Неизвестный", actor2);

        System.out.println("\nЛибретто оперы:");
        opera.printLibretto();

        System.out.println("\nЛибретто балета:");
        ballet.printLibretto();
    }
}
