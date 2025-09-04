public class Keyword_Tutorial {
    int id;

    public void printId(int id) {
        this.id = id;
    }

    public void showId() {
        System.out.println("ID: " + id);
    }

    public static void main(String[] args) {
        Keyword_Tutorial keywordTutorial = new Keyword_Tutorial();
        keywordTutorial.printId(10);
        keywordTutorial.showId();
    }
}

//this keyword is a refernce variable which refers to current object
