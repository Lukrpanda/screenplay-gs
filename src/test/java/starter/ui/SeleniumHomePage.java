package starter.ui;

import net.serenitybdd.screenplay.targets.Target;

public class SeleniumHomePage {

    // Target del Caso 2
    public static final Target BOTON_DOCUMENTACION = Target.the("Botón de Documentación")
            .locatedBy("//a[contains(@class, 'nav-link') and contains(@href, '/documentation')]");

    // Targets del Caso 3
    public static final Target BOTON_ABRIR_BUSQUEDA = Target.the("Botón con forma de lupa para abrir el buscador")
            .locatedBy("//button[contains(@class, 'DocSearch-Button')]");

    public static final Target CAJA_DE_BUSQUEDA = Target.the("Caja de texto donde se escribe la búsqueda")
            .locatedBy("//input[@class='DocSearch-Input']");
}