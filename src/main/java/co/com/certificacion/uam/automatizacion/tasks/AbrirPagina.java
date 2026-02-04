package co.com.certificacion.uam.automatizacion.tasks;


import co.com.certificacion.uam.automatizacion.page.DemoQA;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;


public class AbrirPagina implements Task {

    private DemoQA IrAForms;

   @Override
    public <T extends Actor> void performAs(T theActor) {
       theActor.attemptsTo(Open.browserOn(IrAForms));
    }

    public static AbrirPagina demoqa(){
        return Tasks.instrumented(AbrirPagina.class);
    }
}
