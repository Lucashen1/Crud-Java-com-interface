package org.example.demo6.TelasController;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import org.example.demo6.Equipe.DadosFuncionarios;
import org.example.demo6.Equipe.Funcionario;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Tela5Controller {

    @FXML private TextField txtID, txtNome;
    @FXML private TableView<Funcionario> TabelaFuncionarios;
    @FXML private TableColumn<Funcionario, Integer> colunaID;
    @FXML private TableColumn<Funcionario, String> colunaNome;
    @FXML private TableColumn<Funcionario, String> colunaSetor;
    @FXML private TableColumn<Funcionario, String> colunaFuncao;
    @FXML private TableColumn<Funcionario, String> colunaAcesso;

    private List<Funcionario> lista;

    @FXML
    public void initialize() {

        //setCelValueFactory diz quem vai receber // PropertyValuesFactory diz qual o atributo do Funcionario
        colunaID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colunaNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colunaSetor.setCellValueFactory(new PropertyValueFactory<>("setor"));
        colunaFuncao.setCellValueFactory(new PropertyValueFactory<>("cargo"));
        colunaAcesso.setCellValueFactory(new PropertyValueFactory<>("acesso"));
    }

    //Recebe a lista de registro feita na tela2Controller e mostra na tableView
    public void receberLista(List<Funcionario> lista) {

        this.lista = DadosFuncionarios.listaTotal;

        //Fornece os objetos na tabela
        TabelaFuncionarios.setItems(
                FXCollections.observableArrayList(this.lista)
        );
    }

    @FXML
    public void procuraFuncionario(ActionEvent event) {


        String nome = txtNome.getText().trim();
        String id = txtID.getText().trim();

        if (lista == null) {
            return;
        }

        List<Funcionario> resultado = new ArrayList<>();

        for (Funcionario f : lista) {

            //
            boolean correspondeNome = nome.isEmpty() || f.getNome().equalsIgnoreCase(nome);
            boolean correspondeID = id.isEmpty() || String.valueOf(f.getId()).equals(id);

            if (correspondeNome && correspondeID) {
                resultado.add(f);
            }
        }

        TabelaFuncionarios.setItems(

                FXCollections.observableArrayList(resultado)
        );
    }

    @FXML
    public void excluirFuncionario(ActionEvent event) {

        // Pega o funcionário selecionado na tabela
        Funcionario funcionario = TabelaFuncionarios.getSelectionModel().getSelectedItem();

        // Verifica se algum funcionário foi selecionado
        if (funcionario == null) {
            return;
        }

        // Remove da lista principal
        DadosFuncionarios.listaTotal.remove(funcionario);

        // Remove das listas específicas
        DadosFuncionarios.listaGerente.remove(funcionario);
        DadosFuncionarios.listaEstagiario.remove(funcionario);
        DadosFuncionarios.listaSupervisor.remove(funcionario);

        // Atualiza a tabela
        TabelaFuncionarios.getItems().remove(funcionario);
    }

    //Botao para a segunda tela
    @FXML
    protected void abrirSegundaTela(ActionEvent event) throws IOException {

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
    protected void abrirTerceiraTela(ActionEvent event) throws IOException {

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
    protected void fecharAPP(ActionEvent event) {

        Platform.exit();

    }

}
