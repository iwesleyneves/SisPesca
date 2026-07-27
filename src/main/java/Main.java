import repository.SisPescaRepository;
import service.CooperadoService;
import service.CriadouroService;
import service.ManejoService;
import service.RelatorioService;
import ui.MenuConsole;

// Classe principal do sistema SisPesca.
// Responsável por inicializar as camadas de dados, serviços e a interface do usuário.
public class Main {

    // Ponto de entrada da aplicação.
    public static void main(String[] args) {

        // Inicializa o repositório para armazenamento de dados em memória
        SisPescaRepository repository = new SisPescaRepository();

        // Instancia os serviços contendo as regras de negócio
        CooperadoService cooperadoService = new CooperadoService(repository);
        CriadouroService criadouroService = new CriadouroService(repository);
        ManejoService manejoService = new ManejoService(repository);
        RelatorioService relatorioService = new RelatorioService(repository);

        // Injeta os serviços na camada de apresentação (interface CLI)
        MenuConsole menu = new MenuConsole(cooperadoService, criadouroService, manejoService, relatorioService);

        // Inicia o menu interativo do console
        menu.iniciar();

    }
}
