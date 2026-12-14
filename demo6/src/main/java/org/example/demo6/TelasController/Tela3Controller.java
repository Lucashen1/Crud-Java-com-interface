package org.example.demo6.TelasController;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import java.util.ArrayList;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import org.example.demo6.Equipe.DadosFuncionarios;
import org.example.demo6.Equipe.Funcionario;
import org.example.demo6.Equipe.Gerente;

import java.io.IOException;
import java.util.List;

public class Tela3Controller {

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
        Tela5Controller controller = loader.getController();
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
