package theatre;

import java.util.ArrayList;
import java.util.List;

public class Show {

    protected String title;
    protected int duration;
    protected Director director;
    protected List<Actor> listOfActors = new ArrayList<>();

    public Show(String title, int duration, Director director) {
        if (duration <= 0) {
            throw new IllegalArgumentException("Длительность должна быть положительной");
        }
        this.title = title;
        this.duration = duration;
        this.director = director;
    }

    public void printDirectorInfo() {
        System.out.println("Режиссёр: " + director);
    }

    public void printActors() {
        System.out.println("Актёры спектакля «" + title + "»:");
        if (listOfActors.isEmpty()) {
            System.out.println("— актёров нет");
            return;
        }
        for (Actor actor : listOfActors) {
            System.out.println("— " + actor);
        }
    }

    public void addActor(Actor actor) {
        if (listOfActors.contains(actor)) {
            System.out.println("⚠ Актёр уже добавлен: " + actor);
            return;
        }
        listOfActors.add(actor);
    }

    public void replaceActor(String surname, Actor newActor) {

        List<Actor> foundActors = new ArrayList<>();

        for (Actor actor : listOfActors) {
            if (actor.getSurname().equals(surname)) {
                foundActors.add(actor);
            }
        }

        if (foundActors.isEmpty()) {
            System.out.println("⚠ Актёр с фамилией " + surname + " не найден");
            return;
        }

        if (foundActors.size() > 1) {
            System.out.println("⚠ Найдено несколько актёров с фамилией " + surname
                    + ". Замена невозможна.");
            return;
        }

        if (listOfActors.contains(newActor)) {
            System.out.println("⚠ Актёр уже есть в спектакле: " + newActor);
            return;
        }

        int index = listOfActors.indexOf(foundActors.get(0));
        listOfActors.set(index, newActor);
    }
}
