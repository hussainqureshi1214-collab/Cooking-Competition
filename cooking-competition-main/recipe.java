class recipe implements rateable {
    private String name;
    private double rating;
    private String ingredients;

    recipe(String name, String ingredients) {
        setName(name);
        setIngredients(ingredients);
    }

    public String getName() {
        return name;
    }

    public double getRating() {
        return rating;
    }

    public String getIngredients() {
        return ingredients;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void addRating(double rating) {
        this.rating = rating;
    }

    public void setIngredients(String ingredients) {
        this.ingredients = ingredients;
    }

    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        recipe other = (recipe) obj;
        return name.equals(other.name) && ingredients.equals(other.ingredients);
    }

    public String toString() {
        return name + " (Rating: " + rating + ")";
    }

    public void printRecipe() {
        System.out.println(name);
        System.out.println(rating);
        System.out.println(ingredients);
    }
}
