package HomeWork_M1;

import java.util.List;

public final class Chef {
    private final Recipe recipe;

    public Chef(List<String> ingredients) {
        this.recipe = new Recipe(ingredients);
    }
    public Recipe getRecipe() {
        return recipe.copy();
    }
}
