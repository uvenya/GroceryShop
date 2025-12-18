package Menu;

public abstract class MenuController {
    public String menuName;

    public MenuController(String name) {
        this.menuName = name;
    }

    public abstract void operations();
}
