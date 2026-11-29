package boundary.utility;

import control.AdminController;
import entity.User;

public class AdminGuiFactory extends UserGuiFactory {
    private User user;
    private AdminController controller;

    public AdminGuiFactory(User user) {
        this.user = user;
        this.controller = new AdminController();
    }

    @Override
    public Header createHeader() {
        return new AdminHeader(user);
    }

    @Override
    public MidSection createMidSection() {
        return new AdminMidSection();
    }

    @Override
    public Body createBody() {
        return new AdminBody(controller);
    }
}
