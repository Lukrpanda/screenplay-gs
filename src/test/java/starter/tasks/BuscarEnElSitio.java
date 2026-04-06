package starter.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.targets.Target;
import starter.ui.SeleniumHomePage;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class BuscarEnElSitio implements Task {

    private final String palabraABuscar;

    public BuscarEnElSitio(String palabraABuscar) {
        this.palabraABuscar = palabraABuscar;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Definimos el primer resultado que aparece en la lista de búsqueda
        Target PRIMER_RESULTADO = Target.the("Primer resultado de la búsqueda")
                .locatedBy("//li[@id='docsearch-item-0']//a");

        actor.attemptsTo(
            // 1. Abrir buscador
            Click.on(SeleniumHomePage.BOTON_ABRIR_BUSQUEDA),
            
            // 2. Esperar y escribir
            WaitUntil.the(SeleniumHomePage.CAJA_DE_BUSQUEDA, isVisible()).forNoMoreThan(5).seconds(),
            Enter.theValue(palabraABuscar).into(SeleniumHomePage.CAJA_DE_BUSQUEDA),
            
            // 3. EN LUGAR DE ENTER: Esperamos a que aparezca el resultado y le damos CLIC
            WaitUntil.the(PRIMER_RESULTADO, isVisible()).forNoMoreThan(5).seconds(),
            Click.on(PRIMER_RESULTADO)
        );
    }

    public static BuscarEnElSitio laPalabra(String palabraABuscar) {
        return Tasks.instrumented(BuscarEnElSitio.class, palabraABuscar);
    }
}