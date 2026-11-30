package boundary.utility;

import control.FlightAgentController;
import entity.User;

// Concrete factory in the Abstract Factory pattern for the flight agent dashboard.
public class FlightAgentGuiFactory extends UserGuiFactory {
    private User user;
    private FlightAgentController controller;

    public FlightAgentGuiFactory(User user) {
        this.user = user;
        // Share one controller across the dashboard body panels.
        this.controller = new FlightAgentController();
    }

    @Override
    public Header createHeader() {
        return new FlightAgentHeader(user);
    }

    @Override
    public MidSection createMidSection() {
        return new FlightAgentMidSection();
    }

    @Override
    public Body createBody() {
        return new FlightAgentBody(controller);
    }
}
