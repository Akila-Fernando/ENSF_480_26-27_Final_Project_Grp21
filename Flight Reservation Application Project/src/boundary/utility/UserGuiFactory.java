package boundary.utility;

// abstract factory: each role (admin, customer, agent) has its own factory
// that creates a matching header, mid section, and body
public abstract class UserGuiFactory {
    public abstract Header createHeader();
    public abstract MidSection createMidSection();
    public abstract Body createBody();
}
