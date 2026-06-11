import java.util.ArrayList;
import java.util.List;

abstract class chef implements rateable {
    private int id;
    private String name;
    protected double rating;
    private List<Double> ratings = new ArrayList<>();
    private List<recipe> recipes = new ArrayList<>();

    chef(int id, String name) {
        setId(id);
        setName(name);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<recipe> getrecipes() {
        return recipes;
    }

    public List<Double> getratings() {
        return ratings;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        chef other = (chef) obj;
        return id == other.id && name.equals(other.name);
    }

    public String toString() {
        return name + " (ID: " + id + ", Rating: " + rating + ")";
    }

    public void setRecipes(List<recipe> recipes) throws recipelimit {
        this.recipes = recipes;
    }

    public void addRecipe(recipe recipe) {
        recipes.add(recipe);
    }

    public void removeRecipe(recipe recipe) {
        recipes.remove(recipe);
    }

    public void printRecipes() {
        for (recipe recipe : recipes) {
            System.out.println(recipe);
        }
    }

    public void printRating() {
        System.out.println(rating);
    }

    public void printAll() {
        printRecipes();
        printRating();
    }
}
