import java.util.List;

class seniorchef extends chef {
    private int yearsOfExperience;

    seniorchef(int id, String name, int yearsOfExperience) {
        super(id, name);
        setYearsOfExperience(yearsOfExperience);
    }

    public int getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(int yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public void addRating(double rating) {
        getratings().add(rating);
        setRating();
    }

    private void setRating() {
        double sum = 0;
        for (double rating : getratings()) {
            sum += rating;
        }
        sum = sum / getratings().size();
        for (recipe recipe : getrecipes()) {
            sum += recipe.getRating();
        }
        sum = sum / (getrecipes().size() + 1);
        this.rating = sum + (yearsOfExperience * 0.1);
    }

    public double getRating() {
        return rating;
    }

    @Override
    public void setRecipes(List<recipe> recipes) throws recipelimit {
        if (recipes.size() > 3) {
            throw new recipelimit("Senior chefs can only have 3 recipes");
        }
        super.setRecipes(recipes);
    }
}
