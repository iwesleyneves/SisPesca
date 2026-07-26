import repository.SisPescaRepository;
import service.CooperadoService;
import service.CriadouroService;
import service.ManejoService;
import service.RelatorioService;
import ui.MenuConsole;

public class Main {
    public static void main(String[] args) {

        // Inicializa o gerenciador de dados em memória
        SisPescaRepository repository = new SisPescaRepository();

        // Inicializa os serviços de negócio
        CooperadoService cooperadoService = new CooperadoService(repository);
        CriadouroService criadouroService = new CriadouroService(repository);
        ManejoService manejoService = new ManejoService(repository);
        RelatorioService relatorioService = new RelatorioService(repository);

        // Injeta os serviços no menu de interface do console
        MenuConsole menu = new MenuConsole(cooperadoService, criadouroService, manejoService, relatorioService);

        // Inicia o loop interativo do terminal
        menu.iniciar();

    }
}
