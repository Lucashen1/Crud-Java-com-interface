package org.example.demo6.TelasController;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;

import java.time.LocalDate;
import java.util.ArrayList;

import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import org.example.demo6.Equipe.DadosFuncionarios;
import org.example.demo6.Equipe.Funcionario;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class Tela4Controller {


    //Edicao
    @FXML private ChoiceBox<String> cargoEdita, setorEdita;
    @FXML private DatePicker dataEdita;
    @FXML private TextField idEdita, nomeEdita, CPFEdita, telefoneEdita, emailEdita, logradouroEdita, bairroEdita,
                                numeroEdita, CEPEdita, cidadeEdita, estadoEdita;


    private List<Funcionario> lista;

    @FXML
    public void receberLista(List<Funcionario> lista){

        this.lista = DadosFuncionarios.listaTotal;


    }
    @FXML
    public void initialize() {

        idEdita.setOnAction(event -> {
            editaFuncionario(event);
        });

    }


    @FXML
    public void editaFuncionario(ActionEvent event){

        String id = idEdita.getText();
        Funcionario funcionarioEditado;

        for(Funcionario funcionario : lista){

            if (id.equals(String.valueOf(funcionario.getId()))){

                nomeEdita.setText(funcionario.getNome());
                CPFEdita.setText(funcionario.getCpf());
                telefoneEdita.setText(funcionario.getTelefone());
                emailEdita.setText(funcionario.getEmail());
                logradouroEdita.setText(funcionario.getLogradouro());
                bairroEdita.setText(funcionario.getBairro());
                numeroEdita.setText(funcionario.getNumero());
                CEPEdita.setText(funcionario.getCEP());
                cidadeEdita.setText(funcionario.getCidade());
                estadoEdita.setText(funcionario.getEstado());
                setorEdita.setValue(funcionario.getSetor());
                cargoEdita.setValue(funcionario.getCargo());

                break;

            }
        }
    }

    @FXML
    public void salvaFuncionarioEditado(ActionEvent event){

        String id = idEdita.getText();
        Funcionario funcionarioEditado = null;

        for(Funcionario funcionario : lista){

            if(id.equals(String.valueOf(funcionario.getId()))){

                funcionarioEditado = funcionario;
                break;
            }

        }


        if(funcionarioEditado == null){

            return;

        } else {

            funcionarioEditado.setNome(nomeEdita.getText());
            funcionarioEditado.setCpf(CPFEdita.getText());
            funcionarioEditado.setEmail(emailEdita.getText());
            funcionarioEditado.setCargo(cargoEdita.getValue());
            funcionarioEditado.setSetor(setorEdita.getValue());
            funcionarioEditado.setTelefone(telefoneEdita.getText());
            funcionarioEditado.setCidade(cidadeEdita.getText());
            funcionarioEditado.setEstado(estadoEdita.getText());
            funcionarioEditado.setLogradouro(logradouroEdita.getText());
            funcionarioEditado.setBairro(bairroEdita.getText());
            funcionarioEditado.setNumero(numeroEdita.getText());
            funcionarioEditado.setCEP(CEPEdita.getText());
            funcionarioEditado.setDataDeAdmissao(dataEdita.getValue());

        }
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
