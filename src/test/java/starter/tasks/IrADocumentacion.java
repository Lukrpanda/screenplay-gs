package starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import starter.ui.SeleniumHomePage;

// Esta importación estática es la que hace la magia de la espera
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class IrADocumentacion implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
            // 1. Esperamos hasta 10 segundos a que el elemento sea interactuable
            WaitUntil.the(SeleniumHomePage.BOTON_DOCUMENTACION, isClickable()).forNoMoreThan(10).seconds(),
            // 2. Ahora sí, hacemos el clic seguro
            Click.on(SeleniumHomePage.BOTON_DOCUMENTACION)
        );
    }

    public static IrADocumentacion enElMenuSuperior() {
        return Tasks.instrumented(IrADocumentacion.class);
    }
}