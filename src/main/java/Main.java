import repository.SisPescaRepository;
import ui.MenuConsole;

public class Main {
    public static void main(String[] args) {

        //inicializa o gerenciador de dados em memoria
        SisPescaRepository repository = new SisPescaRepository();

        //passa o repositorio para o controle de interface via ingeção de dependencia
        MenuConsole menu = new MenuConsole(repository);

        //inicia o loop interativo do terminal
        menu.iniciar();

    }
}
