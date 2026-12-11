package HomeWork_M1;

import java.util.List;

public final class Recipe {
    private List <String> ingredients;

    public Recipe(List<String> ingredients) {
        this.ingredients = List.copyOf(ingredients);
    }

    public Recipe copy(){
        return new Recipe(List.copyOf(ingredients));
    }

    public List<String> getIngredients() {
        return List.copyOf(ingredients);
    }

    public void setIngredients(List<String> ingredients) {
        this.ingredients = List.copyOf(ingredients);
    }
}
