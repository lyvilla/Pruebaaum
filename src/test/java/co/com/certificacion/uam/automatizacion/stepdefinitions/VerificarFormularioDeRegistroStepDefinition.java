package co.com.certificacion.uam.automatizacion.stepdefinitions;


import co.com.certificacion.uam.automatizacion.question.Proceso;
import co.com.certificacion.uam.automatizacion.tasks.AbrirPagina;
import co.com.certificacion.uam.automatizacion.tasks.SeleccionarOpcion;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import net.serenitybdd.screenplay.GivenWhenThen;
import static org.hamcrest.Matchers.equalTo;
import org.openqa.selenium.WebDriver;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;


public class VerificarFormularioDeRegistroStepDefinition {


    @Dado("que el {string} se encuentra en la pagina principal demoqa")
    public void queElSeEncuentraEnLaPaginaPrincipalDemoqa(String actor) {
        theActorCalled(actor).wasAbleTo(AbrirPagina.demoqa());
    }

    @Cuando("el usuario ingrese a la opcion forms")
    public void elUsuarioIngreseALaOpcionForms() {
        theActorInTheSpotlight().attemptsTo(SeleccionarOpcion.practiceForm());
    }

    @Cuando("diligencia el formulario con el archivo de excel")
    public void diligencia_el_formulario_con_el_archivo_de_excel() {

    }

    @Entonces("debera ver el {string}")
    public void debera_ver_el(String mensaje) {

        theActorInTheSpotlight().should(GivenWhenThen.seeThat(Proceso.exitoso(), equalTo(mensaje)));
    }
}
