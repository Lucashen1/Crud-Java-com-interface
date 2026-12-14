package org.example.demo6.TelasController;

import java.time.LocalDate;
import java.util.List;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import org.example.demo6.Equipe.*;

public class HelloController {

    private List<Funcionario> lista;
    @FXML private TableView<Funcionario> tabelaFuncionarios;
    @FXML private TableColumn<Funcionario, String> colunaID;

    @FXML
    public void initialize() {

        // ==================== GERENTES ====================

        Gerente gerente1 = new Gerente(1, "Carlos Silva", "11111111111", LocalDate.of(2022, 1, 10), "carlos@email.com", "Gerente", "Produção", "44999991111", "Maringá", "PR", "Rua A", "Centro", "100", "87010000", "Total");
        DadosFuncionarios.listaGerente.add(gerente1);
        DadosFuncionarios.listaTotal.add(gerente1);

        Gerente gerente2 = new Gerente(2, "Ana Souza", "22222222222", LocalDate.of(2021, 5, 15), "ana@email.com", "Gerente", "Compras", "44999992222", "Maringá", "PR", "Rua B", "Zona 01", "200", "87013000", "Total");
        DadosFuncionarios.listaGerente.add(gerente2);
        DadosFuncionarios.listaTotal.add(gerente2);

        Gerente gerente3 = new Gerente(3, "Roberto Lima", "33333333333", LocalDate.of(2020, 3, 20), "roberto@email.com", "Gerente", "Vendas", "44999993333", "Londrina", "PR", "Rua C", "Centro", "300", "86010000", "Total");
        DadosFuncionarios.listaGerente.add(gerente3);
        DadosFuncionarios.listaTotal.add(gerente3);

        Gerente gerente4 = new Gerente(4, "Fernanda Costa", "44444444444", LocalDate.of(2023, 7, 5), "fernanda@email.com", "Gerente", "Produção", "44999994444", "Maringá", "PR", "Rua D", "Zona 02", "400", "87020000", "Total");
        DadosFuncionarios.listaGerente.add(gerente4);
        DadosFuncionarios.listaTotal.add(gerente4);

        Gerente gerente5 = new Gerente(5, "Marcos Oliveira", "55555555555", LocalDate.of(2019, 11, 12), "marcos@email.com", "Gerente", "Compras", "44999995555", "Curitiba", "PR", "Rua E", "Centro", "500", "80010000", "Total");
        DadosFuncionarios.listaGerente.add(gerente5);
        DadosFuncionarios.listaTotal.add(gerente5);


        // ==================== ESTAGIÁRIOS ====================

        Estagiario estagiario1 = new Estagiario(6, "Pedro Santos", "66666666666", LocalDate.of(2025, 2, 10), "pedro@email.com", "Estagiário", "Vendas", "44999996666", "Maringá", "PR", "Rua F", "Centro", "600", "87010000", "Sem acesso");
        DadosFuncionarios.listaEstagiario.add(estagiario1);
        DadosFuncionarios.listaTotal.add(estagiario1);

        Estagiario estagiario2 = new Estagiario(7, "Julia Martins", "77777777777", LocalDate.of(2025, 3, 15), "julia@email.com", "Estagiária", "Produção", "44999997777", "Maringá", "PR", "Rua G", "Zona 01", "700", "87013000", "Sem acesso");
        DadosFuncionarios.listaEstagiario.add(estagiario2);
        DadosFuncionarios.listaTotal.add(estagiario2);

        Estagiario estagiario3 = new Estagiario(8, "Lucas Ferreira", "88888888888", LocalDate.of(2025, 4, 20), "lucas@email.com", "Estagiário", "Compras", "44999998888", "Londrina", "PR", "Rua H", "Centro", "800", "86010000", "Sem acesso");
        DadosFuncionarios.listaEstagiario.add(estagiario3);
        DadosFuncionarios.listaTotal.add(estagiario3);

        Estagiario estagiario4 = new Estagiario(9, "Mariana Alves", "99999999999", LocalDate.of(2025, 5, 5), "mariana@email.com", "Estagiária", "Vendas", "44999990000", "Curitiba", "PR", "Rua I", "Centro", "900", "80010000", "Sem acesso");
        DadosFuncionarios.listaEstagiario.add(estagiario4);
        DadosFuncionarios.listaTotal.add(estagiario4);

        Estagiario estagiario5 = new Estagiario(10, "Gabriel Rocha", "10101010101", LocalDate.of(2025, 6, 12), "gabriel@email.com", "Estagiário", "Produção", "44999990101", "Maringá", "PR", "Rua J", "Zona 02", "1000", "87020000", "Sem acesso");
        DadosFuncionarios.listaEstagiario.add(estagiario5);
        DadosFuncionarios.listaTotal.add(estagiario5);


        // ==================== SUPERVISORES ====================

        Supervisor supervisor1 = new Supervisor(11, "Ricardo Mendes", "12121212121", LocalDate.of(2022, 8, 10), "ricardo@email.com", "Supervisor", "Compras", "44999991212", "Maringá", "PR", "Rua K", "Centro", "1100", "87010000", "Moderado");
        DadosFuncionarios.listaSupervisor.add(supervisor1);
        DadosFuncionarios.listaTotal.add(supervisor1);

        Supervisor supervisor2 = new Supervisor(12, "Patricia Gomes", "13131313131", LocalDate.of(2021, 9, 15), "patricia@email.com", "Supervisor", "Vendas", "44999991313", "Maringá", "PR", "Rua L", "Zona 01", "1200", "87013000", "Moderado");
        DadosFuncionarios.listaSupervisor.add(supervisor2);
        DadosFuncionarios.listaTotal.add(supervisor2);

        Supervisor supervisor3 = new Supervisor(13, "Eduardo Ribeiro", "14141414141", LocalDate.of(2020, 10, 20), "eduardo@email.com", "Supervisor", "Produção", "44999991414", "Londrina", "PR", "Rua M", "Centro", "1300", "86010000", "Moderado");
        DadosFuncionarios.listaSupervisor.add(supervisor3);
        DadosFuncionarios.listaTotal.add(supervisor3);

        Supervisor supervisor4 = new Supervisor(14, "Camila Nunes", "15151515151", LocalDate.of(2023, 12, 5), "camila@email.com", "Supervisor", "Compras", "44999991515", "Curitiba", "PR", "Rua N", "Centro", "1400", "80010000", "Moderado");
        DadosFuncionarios.listaSupervisor.add(supervisor4);
        DadosFuncionarios.listaTotal.add(supervisor4);

        Supervisor supervisor5 = new Supervisor(15, "Felipe Cardoso", "16161616161", LocalDate.of(2022, 6, 12), "felipe@email.com", "Supervisor", "Vendas", "44999991616", "Maringá", "PR", "Rua O", "Zona 02", "1500", "87020000", "Moderado");
        DadosFuncionarios.listaSupervisor.add(supervisor5);
        DadosFuncionarios.listaTotal.add(supervisor5);

    }

    //Botao para a segunda tela
    @FXML
    protected void abrirSegundaTela(ActionEvent event) throws IOException{

        //acha a 2 tela e importa as classes
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/demo6/tela2.fxml")
        );

        //le o fxmL e cria os componentes
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.show();

    }

    @FXML
    protected void abrirTerceiraTela(ActionEvent event) throws IOException{

        //acha a tela e importa as classes
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/demo6/tela3.fxml")
        );

        //le o fxmL e cria os componentes
        Parent root = loader.load();

        Tela3Controller controller = loader.getController();

        controller.receberLista(this.lista);

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.show();

    }

    @FXML
    protected void abrirQuartaTela(ActionEvent event) throws IOException{

        //acha a tela e importa as classes
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/demo6/tela4.fxml")
        );

        //le o fxmL e cria os componentes
        Parent root = loader.load();
        Tela4Controller controller = loader.getController();

        controller.receberLista(this.lista);

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(root));
        stage.show();

    }

    @FXML
    protected void abrirQuintaTela(ActionEvent event) throws IOException{

        //acha a tela e importa as classes
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/demo6/tela5.fxml")
        );

        //le o fxmL e cria os componentes
        Parent root = loader.load();
        Tela3Controller controller = loader.getController();

        controller.receberLista(this.lista);

        Stage stage = (Stage) ((Node) event.getSource())
                .getScene().getWindow();

        stage.setScene(new Scene(root));

        stage.show();

    }

    @FXML
    protected void fecharAPP(ActionEvent event) {

        Platform.exit();

    }


}
