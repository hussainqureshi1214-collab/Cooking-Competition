import java.time.LocalDate;
import java.util.List;

class cookingcontest {
    private List<chef> chefs;
    private LocalDate date;
    private int prizeMoney;
    private chef winner;

    public cookingcontest(List<chef> chefs, LocalDate date, int prizeMoney) {
        setChefs(chefs);
        setDate(date);
        setPrizeMoney(prizeMoney);
    }

    public List<chef> getChefs() {
        return chefs;
    }

    public LocalDate getDate() {
        return date;
    }

    public int getPrizeMoney() {
        return prizeMoney;
    }

    public void setChefs(List<chef> chefs) {
        this.chefs = chefs;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setPrizeMoney(int prizeMoney) {
        this.prizeMoney = prizeMoney;
    }

    public void addChef(chef chef) {
        chefs.add(chef);
    }

    public void removeChef(chef chef) {
        chefs.remove(chef);
    }

    public void printChefs() {
        for (chef chef : chefs) {
            System.out.println(chef);
        }
    }

    public void printDate() {
        System.out.println(date);
    }

    public void printPrizeMoney() {
        System.out.println(prizeMoney);
    }

    public void printRating() {
        for (chef chef : chefs) {
            System.out.println(chef.getRating());
            for (recipe recipe : chef.getrecipes()) {
                System.out.println(recipe.getRating());
            }
        }
    }

    public void printwinner() {
        this.winner = chefs.get(0);
        for (chef chef : chefs) {
            if (chef.getRating() > winner.getRating()) {
                this.winner = chef;
            }
        }
        System.out.println(winner);
    }
}