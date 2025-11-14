package duan1.view.layout.model;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Model_Menu {

    String icon;
    String name;
    MenuType type;

    public Icon toIcon() {
        return new ImageIcon(getClass().getResource("/duan1/view/layout/icon/" + icon + ".png"));
    }

    public static enum MenuType {
        TITLE, MENU, EMPTY
    }

}
