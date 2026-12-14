package org.example.demo6.TelasController;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.example.demo6.Equipe.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

public class Tela2Controller {

    //Define as ids dos campos, caixas de escolhas e selecionar data
    private List<Funcionario> lista;
    @FXML
    private Button botaoRegistro;
    @FXML
    private TextField idPadrao;
    @FXML
    private TextField txtNome, txtCpf, txtEmail, txtTelefone, txtLogradouro, txtBairro, txtNumero, txtCEP, txtCidade, txtEstado;
    @FXML
    private ChoiceBox<String> choiceSetor, choiceCargo;
    @FXML
    private DatePicker dataAdmissao;

    public void limparCampos() {

        txtNome.clear();
        txtCpf.clear();
        txtEmail.clear();
        dataAdmissao.setValue(null);
        choiceCargo.setValue(null);
        choiceSetor.setValue(null);
        txtTelefone.clear();
        txtLogradouro.clear();
        txtBairro.clear();
        txtNumero.clear();
        txtCEP.clear();
        txtCidade.clear();
        txtEstado.clear();

    }

    @FXML
    public void initialize() {


        idPadrao.setText(String.valueOf(DadosFuncionarios.listaTotal.size() + 1));
        System.out.println("Tela2Controller foi iniciado!");
        System.out.println("Cargo: " + choiceCargo);
        System.out.println("Setor: " + choiceSetor);

        //Define as opções do choiceBox
        choiceCargo.getItems().addAll(
                "Gerente",
                "Supervisor",
                "Estagiario"
        );

        choiceSetor.getItems().addAll(
                "Producao",
                "Compras",
                "Vendas"
        );

        idPadrao.setText(String.valueOf(DadosFuncionarios.listaTotal.size() +1));
    }

    @FXML
    private void cadastrarFuncionario(ActionEvent event) {

        int id = DadosFuncionarios.listaTotal.size() + 1;
        String nome = txtNome.getText();
        String cpf = txtCpf.getText();
        LocalDate dataAdm = dataAdmissao.getValue();
        String email = txtEmail.getText();
        String cargo = choiceCargo.getValue();
        String setor = choiceSetor.getValue();
        String telefone = txtTelefone.getText();
        String cidade = txtCidade.getText();
        String estado = txtEstado.getText();
        String logradouro = txtLogradouro.getText();
        String bairro = txtBairro.getText();
        String numeroResidencial = txtNumero.getText();
        String CEP = txtCEP.getText();


        if (cargo == "Gerente") {

             Gerente gerente = new Gerente(id, nome, cpf, dataAdm, email, cargo, setor, telefone, cidade, estado,
                    logradouro, bairro, numeroResidencial, CEP, "Total");

            System.out.println("Gerente");
            System.out.println(gerente.getId());

            DadosFuncionarios.listaGerente.add(gerente);
            DadosFuncionarios.listaTotal.add(gerente);

        } else if (cargo == "Supervisor") {

            Supervisor supervisor = new Supervisor(id, nome, cpf, dataAdm, email, cargo, setor, telefone, cidade, estado,
                    logradouro, bairro, numeroResidencial, CEP, "Moderado");

            DadosFuncionarios.listaTotal.add(supervisor);
            DadosFuncionarios.listaSupervisor.add(supervisor);

        } else if (cargo == "Estagiario") {

            Estagiario estagiario = new Estagiario(id, nome, cpf, dataAdm, email, cargo, setor, telefone, cidade, estado,
                    logradouro, bairro, numeroResidencial, CEP, "Sem acesso");

            DadosFuncionarios.listaTotal.add(estagiario);
            DadosFuncionarios.listaEstagiario.add(estagiario);

        }


        limparCampos();

        String codConvert = String.valueOf(DadosFuncionarios.listaTotal.size() + 1);
        idPadrao.setText(codConvert);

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
