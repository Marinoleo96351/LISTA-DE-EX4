//Nome: Leonardo Marino Scarparo Silva - RA: 2707012

import java.util.ArrayList;
import java.util.List;

public class TstVeic {

    public static void main(String[] args) {
        Leitura leitura = new Leitura();
        List<Passeio> listaPasseio = new ArrayList<>();
        List<Carga> listaCarga = new ArrayList<>();

        boolean continuar = true;

        System.out.println("\n============= CADASTRO DE VEÍCULOS DE PASSEIO =============");
        while (continuar) {
            Passeio veiculoPasseio = new Passeio();

            System.out.println("\n--- Informações do Veículo de PASSEIO ---");
            veiculoPasseio.setPlaca(leitura.entDados("Digite a placa: "));
            veiculoPasseio.setMarca(leitura.entDados("Digite a marca: "));
            veiculoPasseio.setModelo(leitura.entDados("Digite o modelo: "));
            veiculoPasseio.setCor(leitura.entDados("Digite a cor: "));
            veiculoPasseio.setQtdRodas(Integer.parseInt(leitura.entDados("Digite a quantidade de rodas: ")));
            veiculoPasseio.setVelocMax(Integer.parseInt(leitura.entDados("Digite a velocidade máxima (Km/h): ")));
            veiculoPasseio.setQtdePassageiro(Integer.parseInt(leitura.entDados("Digite a quantidade de passageiros: ")));
            veiculoPasseio.setDataCadastro(leitura.entDados("Digite a data de cadastro (dd/mm/aaaa): "));

            System.out.println("\n--- Informações do MOTOR (Passeio) ---");
            int qtdPistoesP = Integer.parseInt(leitura.entDados("Digite a quantidade de pistões: "));
            int potenciaP = Integer.parseInt(leitura.entDados("Digite a potência (CV): "));
            veiculoPasseio.setMotor(new Motor(qtdPistoesP, potenciaP));

            listaPasseio.add(veiculoPasseio);

            String resp = leitura.entDados("\nDeseja cadastrar outro veículo de PASSEIO? (S/N): ");
            if (!resp.equalsIgnoreCase("S")) {
                continuar = false;
            }
        }

        continuar = true;
        System.out.println("\n\n============= CADASTRO DE VEÍCULOS DE CARGA =============");
        while (continuar) {
            Carga veiculoCarga = new Carga();

            System.out.println("\n--- Informações do Veículo de CARGA ---");
            veiculoCarga.setPlaca(leitura.entDados("Digite a placa: "));
            veiculoCarga.setMarca(leitura.entDados("Digite a marca: "));
            veiculoCarga.setModelo(leitura.entDados("Digite o modelo: "));
            veiculoCarga.setCor(leitura.entDados("Digite a cor: "));
            veiculoCarga.setQtdRodas(Integer.parseInt(leitura.entDados("Digite a quantidade de rodas: ")));
            veiculoCarga.setVelocMax(Integer.parseInt(leitura.entDados("Digite a velocidade máxima (Km/h): ")));
            veiculoCarga.setTara(Integer.parseInt(leitura.entDados("Digite a tara (Kg): ")));
            veiculoCarga.setCargaMax(Integer.parseInt(leitura.entDados("Digite a carga máxima (Kg): ")));
            veiculoCarga.setDataCadastro(leitura.entDados("Digite a data de cadastro (dd/mm/aaaa): "));

            System.out.println("\n--- Informações do MOTOR (Carga) ---");
            int qtdPistoesC = Integer.parseInt(leitura.entDados("Digite a quantidade de pistões: "));
            int potenciaC = Integer.parseInt(leitura.entDados("Digite a potência (CV): "));
            veiculoCarga.setMotor(new Motor(qtdPistoesC, potenciaC));

            listaCarga.add(veiculoCarga);

            String resp = leitura.entDados("\nDeseja cadastrar outro veículo de CARGA? (S/N): ");
            if (!resp.equalsIgnoreCase("S")) {
                continuar = false;
            }
        }

        System.out.println("\n\n==========================================================");
        System.out.println("========= RELATÓRIO DE VEÍCULOS DE PASSEIO =========");
        System.out.println("==========================================================");

        for (Passeio veiculo : listaPasseio) {
            System.out.println("\nPlaca: " + veiculo.getPlaca());
            System.out.println("Marca: " + veiculo.getMarca());
            System.out.println("Modelo: " + veiculo.getModelo());
            System.out.println("Cor: " + veiculo.getCor());
            System.out.println("Qtd. Rodas: " + veiculo.getQtdRodas());
            System.out.println("Velocidade Máxima (Km/h): " + veiculo.getVelocMax());
            System.out.println("Qtd. Passageiros: " + veiculo.getQtdePassageiro());
            System.out.println("Data de Cadastro: " + veiculo.getDataCadastro());
            System.out.println("Motor - Qtd. Pistões: " + veiculo.getMotor().getQtdPistoes());
            System.out.println("Motor - Potência: " + veiculo.getMotor().getPotencia());
            System.out.println("----------------------------------------------------------");
            System.out.println("Velocidade (M/h): " + veiculo.calcVel());
            System.out.println("Cálculo (Soma de letras nos campos String): " + veiculo.calcular());
            System.out.println("==========================================================");
        }

        System.out.println("\n\n========================================================");
        System.out.println("========== RELATÓRIO DE VEÍCULOS DE CARGA ==========");
        System.out.println("========================================================");

        for (Carga veiculo : listaCarga) {
            System.out.println("\nPlaca: " + veiculo.getPlaca());
            System.out.println("Marca: " + veiculo.getMarca());
            System.out.println("Modelo: " + veiculo.getModelo());
            System.out.println("Cor: " + veiculo.getCor());
            System.out.println("Qtd. Rodas: " + veiculo.getQtdRodas());
            System.out.println("Velocidade Máxima (Km/h): " + veiculo.getVelocMax());
            System.out.println("Tara (Kg): " + veiculo.getTara());
            System.out.println("Carga Máxima (Kg): " + veiculo.getCargaMax());
            System.out.println("Data de Cadastro: " + veiculo.getDataCadastro());
            System.out.println("Motor - Qtd. Pistões: " + veiculo.getMotor().getQtdPistoes());
            System.out.println("Motor - Potência: " + veiculo.getMotor().getPotencia());
            System.out.println("----------------------------------------------------------");
            System.out.println("Velocidade (Cm/h): " + veiculo.calcVel());
            System.out.println("Cálculo (Soma de todos os campos numéricos): " + veiculo.calcular());
            System.out.println("========================================================");
        }
    }
}
