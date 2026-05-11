package hooks;

import io.cucumber.java.Before;
import utils.BaseClass;

public class Hooks {

    @Before
    public void beforeScenario() {

        BaseClass.setup();
    }
}