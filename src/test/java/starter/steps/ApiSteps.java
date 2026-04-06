package starter.steps;

import io.cucumber.java.es.*;
import io.cucumber.java.Before;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.rest.questions.ResponseConsequence.seeThatResponse;

public class ApiSteps {

    // Token extraído de tu captura del Playground
    private static final String API_KEY = "reqres_3d75b38222a94bc181a361c29494ea8b";

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Dado("que {word} tiene acceso a la API de ReqRes")
    public void configurarApi(String nombreActor) {
        theActorCalled(nombreActor).whoCan(CallAnApi.at("https://reqres.in"));
    }

    @Entonces("el codigo de respuesta deberia ser {int}")
    public void validarCodigo(int codigo) {
        OnStage.theActorInTheSpotlight().should(
                seeThatResponse("El código de estado es correcto",
                        response -> response.statusCode(codigo))
        );
    }

    @Cuando("consulta los usuarios de la pagina {int}")
    public void consultarUsuarios(int pagina) {
        OnStage.theActorInTheSpotlight().attemptsTo(
            net.serenitybdd.screenplay.rest.interactions.Get.resource("/api/users?page=" + pagina)
                .with(request -> request
                    .header("User-Agent", "Mozilla/5.0")
                    .header("x-api-key", API_KEY)
                    .header("Accept", "*/*"))
        );
    }

    @Cuando("crea un usuario con nombre {string} y trabajo {string}")
    public void crearUsuario(String nombre, String trabajo) {
        String body = String.format("{\"name\":\"%s\", \"job\":\"%s\"}", nombre, trabajo);
        OnStage.theActorInTheSpotlight().attemptsTo(
            net.serenitybdd.screenplay.rest.interactions.Post.to("/api/users")
                .with(request -> request
                    .header("User-Agent", "Mozilla/5.0")
                    .header("x-api-key", API_KEY)
                    .header("Content-Type", "application/json")
                    .body(body))
        );
    }

    @Cuando("actualiza el usuario {string} con nombre {string} y trabajo {string}")
    public void actualizarUsuario(String id, String nombre, String trabajo) {
        String body = String.format("{\"name\":\"%s\", \"job\":\"%s\"}", nombre, trabajo);
        OnStage.theActorInTheSpotlight().attemptsTo(
            net.serenitybdd.screenplay.rest.interactions.Put.to("/api/users/" + id)
                .with(request -> request
                    .header("User-Agent", "Mozilla/5.0")
                    .header("x-api-key", API_KEY)
                    .header("Content-Type", "application/json")
                    .body(body))
        );
    }

  
}