import java.util.List;

class juniorchef extends chef {
    private seniorchef supervisor;

    juniorchef(int id, String name, seniorchef supervisor) {
        super(id, name);
        setSupervisor(supervisor);
    }

    public seniorchef getSupervisor() {
        return supervisor;
    }

    public void setSupervisor(seniorchef supervisor) {
        this.supervisor = supervisor;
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
        this.rating = sum + (supervisor.getRating() * 0.1);
    }

    public double getRating() {
        return rating;
    }

    @Override
    public void setRecipes(List<recipe> recipes) throws recipelimit {
        if (recipes.size() > 1) {
            throw new recipelimit("Junior chefs can only have 1 recipe");
        }
        super.setRecipes(recipes);
    }

}
