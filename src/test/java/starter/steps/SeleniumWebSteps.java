package starter.steps;

import io.cucumber.java.Before;
import io.cucumber.java.es.*;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import starter.tasks.NavegarA;
import starter.tasks.IrADocumentacion;
import starter.tasks.BuscarEnElSitio;


import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class SeleniumWebSteps {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que {word} esta listo para automatizar")
    public void prepararActor(String nombreActor) {
        theActorCalled(nombreActor);
    }

    @Cuando("navega a la pagina de inicio de Selenium")
    public void navegaALaPaginaDeInicio() {
        theActorInTheSpotlight().attemptsTo(
            NavegarA.laPaginaDeSelenium()
        );
    }

    @Entonces("deberia ver que el titulo de la pestana es {string}")
    public void verificarTituloPestana(String tituloEsperado) {
        theActorInTheSpotlight().attemptsTo(
            Ensure.thatTheCurrentPage().title().isEqualTo(tituloEsperado)
        );
    }

    @Cuando("hace clic en el enlace de Documentacion")
    public void hacerClicEnDocumentacion() {
        theActorInTheSpotlight().attemptsTo(
            IrADocumentacion.enElMenuSuperior() 
        );
    }

 @Entonces("deberia ver que la URL de la pagina contiene {string}")
    public void verificarUrlDeLaPagina(String fragmentoUrl) {
        // Opción B: Espera manual rápida si la anterior no compila por tu versión de Serenity
        try { Thread.sleep(3000); } catch (InterruptedException e) { e.printStackTrace(); }

        theActorInTheSpotlight().attemptsTo(
            Ensure.thatTheCurrentPage().currentUrl().contains(fragmentoUrl)
        );
    }


    @Cuando("busca el termino {string} en el sitio")
    public void buscarTerminoEnElSitio(String palabraABuscar) {
        theActorInTheSpotlight().attemptsTo(
            BuscarEnElSitio.laPalabra(palabraABuscar)
        );
    }



}