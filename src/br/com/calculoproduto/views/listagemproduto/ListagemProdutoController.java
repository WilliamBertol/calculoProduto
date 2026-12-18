package br.com.calculoproduto.views.listagemproduto;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

import javax.swing.JOptionPane;

import br.com.calculoproduto.AmbienteSystem;
import br.com.calculoproduto.Main;
import br.com.calculoproduto.ScreensSystem;
import br.com.calculoproduto.service.ListagemProdutoService;
import br.com.calculoproduto.tableview.ProdutoTableView;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.application.Platform;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;

public class ListagemProdutoController implements Initializable {

	@FXML 
	private Button btnNovo = new Button();
	@FXML 
	private Button btnEditar = new Button();
	@FXML
	private Button btnFornecedor;
	@FXML 
	TableView<ProdutoTableView> listProduto = new TableView<>();
	@FXML
	private Button confirmarFornecedor;
	@FXML
	private Button btnPageEsquerda;
	@FXML
	private Button btnPageDireita;
	@FXML
	private TextField pageQuantidadePorPagina; 
	@FXML
	private TextField pageNumeroPagina;
	@FXML
	private TextField filtroProduto;
	@FXML 
	private TableColumn<ProdutoTableView, SimpleLongProperty> clmCodigo;
	@FXML 
	private TableColumn<ProdutoTableView, SimpleStringProperty> clmDescricao;
	@FXML 
	private TableColumn<ProdutoTableView, SimpleStringProperty> clmFornecedor;
	@FXML 
	private TableColumn<ProdutoTableView, Double> clmCustoMetal;
	@FXML 
	private TableColumn<ProdutoTableView, Double> clmValorBruto;
	@FXML 
	private TableColumn<ProdutoTableView, Double> clmValorMetal;
	@FXML 
	private TableColumn<ProdutoTableView, Double> clmBanho;
	@FXML 
	private TableColumn<ProdutoTableView, Double> clmTotalCusto;
	@FXML 
	private TableColumn<ProdutoTableView, Double> clmCustoGrama;
	@FXML 
	private TableColumn<ProdutoTableView, Double> clmFat;
	@FXML 
	private TableColumn<ProdutoTableView, Double> clmPorcentagem;
	@FXML 
	private Button btnRemover;
	@FXML
	private Label labelTitulo;
	@FXML
	private HBox menuEsquerdo;
	@FXML
	private HBox menuDireito;
	
	private ListagemProdutoService service = new ListagemProdutoService();
			
	@Override
	public void initialize(URL arg0, ResourceBundle arg1) {
		
		iniciarListagem();
		listProduto.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
		btnEditar.disableProperty().bind(listProduto.getSelectionModel().selectedItemProperty().isNull());
		btnRemover.disableProperty().bind(listProduto.getSelectionModel().selectedItemProperty().isNull());
		pageNumeroPagina.setText(String.valueOf(1));
		pageQuantidadePorPagina.setText(String.valueOf(20));
		buscarProdutoPaginado();
		configurarTituloCentralizado();
	}
	
	@FXML
	public void novoRegistro(ActionEvent aa) throws IOException {
		AmbienteSystem ambienteSystem = new AmbienteSystem();
		ScreensSystem screensSystem = Main.getScreensSystem();
		
		FXMLLoader fxmlLoaderCadastroProduto = new FXMLLoader();
		fxmlLoaderCadastroProduto.setLocation(Main.class.getResource(ambienteSystem.getAmbiente() + "cadastroproduto/cadastroProduto.fxml"));
		screensSystem.setCadastroProduto(new Scene((BorderPane) fxmlLoaderCadastroProduto.load()));
		
		Main.changeScreen(screensSystem.getCadastroProduto());
	}
	
	@FXML
	public void buscarProdutosAvancarPaginacao() {
		if (pageNumeroPagina != null || pageQuantidadePorPagina != null) {
			int numeroPagina = Integer.parseInt(pageNumeroPagina.getText()) + 1;
			pageNumeroPagina.setText(String.valueOf(numeroPagina));
			
			buscarProdutoPaginado();
		}
	}
	
	@FXML
	public void buscarProdutosRetrocederPaginacao() {
		 
		if (pageNumeroPagina != null || pageQuantidadePorPagina != null) {
			int quantidadePorPagina = Integer.parseInt(pageNumeroPagina.getText());
			
			if (quantidadePorPagina > 1) {
				quantidadePorPagina = quantidadePorPagina - 1;
				pageNumeroPagina.setText(String.valueOf(quantidadePorPagina));
			}
			
			buscarProdutoPaginado();
		}
	}
	
	@FXML
	public void buscarProdutoPaginado() {
		if (pageNumeroPagina != null || pageQuantidadePorPagina != null) {
			String filtroProduto = buscarFiltroProduto();

			List<ProdutoTableView> produtosTableView = service.buscarProdutoPaginado(Integer.parseInt(pageQuantidadePorPagina.getText()), Integer.parseInt(pageNumeroPagina.getText()), filtroProduto);
			listProduto.setItems(FXCollections.observableArrayList(produtosTableView));
		}
	}

	private String buscarFiltroProduto() {
		if (filtroProduto != null && !filtroProduto.getText().isEmpty() && !filtroProduto.getText().isBlank()) {
			return filtroProduto.getText();
		}
		
		return null;
	}

	@FXML
	public void editarProduto() throws IOException {
		if (listProduto != null && listProduto.getSelectionModel() != null && listProduto.getSelectionModel().getSelectedItem() != null) {
			ProdutoTableView produtoTableView = listProduto.getSelectionModel().getSelectedItem();
			ScreensSystem screensSystem = Main.getScreensSystem();
			AmbienteSystem ambienteSystem = new AmbienteSystem();
			
			FXMLLoader fxmlLoaderCadastroProduto = new FXMLLoader();
			fxmlLoaderCadastroProduto.setLocation(Main.class.getResource(ambienteSystem.getAmbiente() + "cadastroproduto/cadastroProduto.fxml"));
			screensSystem.setCadastroProduto(new Scene((BorderPane) fxmlLoaderCadastroProduto.load()));

			Scene cadastroProduto = Main.getScreensSystem().getCadastroProduto();
			cadastroProduto.setUserData(produtoTableView.getIdProduto());
			
			Main.changeScreen(cadastroProduto, "cadastroProduto", "idProduto");
		}
	}

	@FXML
	public void editarProdutoCliqueDuplo(MouseEvent event) throws IOException {
		if (listProduto != null && listProduto.getSelectionModel() != null 
				&& listProduto.getSelectionModel().getSelectedItem() != null && event.getClickCount() == 2) {
			ProdutoTableView produtoTableView = listProduto.getSelectionModel().getSelectedItem();
			ScreensSystem screensSystem = Main.getScreensSystem();
			AmbienteSystem ambienteSystem = new AmbienteSystem();
			
			FXMLLoader fxmlLoaderCadastroProduto = new FXMLLoader();
			fxmlLoaderCadastroProduto.setLocation(Main.class.getResource(ambienteSystem.getAmbiente() + "cadastroproduto/cadastroProduto.fxml"));
			screensSystem.setCadastroProduto(new Scene((BorderPane) fxmlLoaderCadastroProduto.load()));

			Scene cadastroProduto = Main.getScreensSystem().getCadastroProduto();
			cadastroProduto.setUserData(produtoTableView.getIdProduto());
			
			Main.changeScreen(cadastroProduto, "cadastroProduto", "idProduto");
		}
	}
	
	@FXML 
	public void novoFornecedor(ActionEvent aa) throws IOException {
		ScreensSystem screensSystem = Main.getScreensSystem();
		AmbienteSystem ambienteSystem = new AmbienteSystem();
		
		FXMLLoader fxmlLoaderListagemFornecedor = new FXMLLoader();
		fxmlLoaderListagemFornecedor.setLocation(Main.class.getResource(ambienteSystem.getAmbiente() + "listagemfornecedor/listagemFornecedor.fxml"));
		screensSystem.setListagemFornecedor(new Scene((AnchorPane) fxmlLoaderListagemFornecedor.load()));
		
		Main.changeScreen(screensSystem.getListagemFornecedor());
	}

	@FXML 
	public void removerProduto() {
		ProdutoTableView selectedItem = listProduto.getSelectionModel().getSelectedItem();
		
		if (selectedItem != null && selectedItem.getIdProduto() != null) {
			String descricao = selectedItem.getDescricao();
			
			service.removerProduto(selectedItem.getIdProduto().longValue());
			buscarProdutoPaginado();
			
			JOptionPane.showMessageDialog(null, "O produto: " + descricao + "Foi removido com sucesso!");
		} else {
			JOptionPane.showMessageDialog(null, "Erro: nenhum produto foi selecionado.");
		}
	}
	
	@FXML 
	public void logout() {
		try {
			AmbienteSystem ambienteSystem = new AmbienteSystem();
			ScreensSystem screensSystem = Main.getScreensSystem();
			FXMLLoader fxmlLoaderAutenticacao = new FXMLLoader();
			fxmlLoaderAutenticacao.setLocation(Main.class.getResource(ambienteSystem.getAmbiente() + "autenticacao/autenticacao.fxml"));
			screensSystem.setAutenticacao(new Scene((AnchorPane) fxmlLoaderAutenticacao.load()));
			Main.changeScreen(screensSystem.getAutenticacao());
		} catch (IOException e) {
			e.printStackTrace();
		}
	} 
	
	@FXML 
	public void alterarSenha() {
		try {
			AmbienteSystem ambienteSystem = new AmbienteSystem();
			FXMLLoader fxmlLoaderMudarSenha = new FXMLLoader();
			fxmlLoaderMudarSenha.setLocation(Main.class.getResource(ambienteSystem.getAmbiente() + "alterarsenha/alterarSenha.fxml"));
			Main.changeScreen(new Scene((AnchorPane) fxmlLoaderMudarSenha.load()));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	private boolean ajusteTituloAgendado;
	private int tentativasAjusteTitulo;

	private void agendarAjusteTitulo() {
		if (ajusteTituloAgendado) {
			return;
		}
		ajusteTituloAgendado = true;
		Platform.runLater(() -> {
			ajusteTituloAgendado = false;
			ajustarTituloCentralizado();
		});
	}

	private void configurarTituloCentralizado() {
		if (labelTitulo == null || menuEsquerdo == null || !(labelTitulo.getParent() instanceof StackPane)) {
			return;
		}
		StackPane container = (StackPane) labelTitulo.getParent();
		container.widthProperty().addListener((obs, oldV, newV) -> agendarAjusteTitulo());
		labelTitulo.widthProperty().addListener((obs, oldV, newV) -> agendarAjusteTitulo());
		menuEsquerdo.widthProperty().addListener((obs, oldV, newV) -> agendarAjusteTitulo());
		if (menuDireito != null) {
			menuDireito.widthProperty().addListener((obs, oldV, newV) -> agendarAjusteTitulo());
		}
		agendarAjusteTitulo();
	}

	private void ajustarTituloCentralizado() {
		if (labelTitulo == null || menuEsquerdo == null || !(labelTitulo.getParent() instanceof StackPane)) {
			return;
		}
		StackPane container = (StackPane) labelTitulo.getParent();
		double largura = container.getWidth();
		double tituloLargura = labelTitulo.prefWidth(-1);
		if (largura <= 0 || tituloLargura <= 0 || menuEsquerdo.getWidth() <= 0) {
			if (container.getScene() != null && tentativasAjusteTitulo < 5) {
				tentativasAjusteTitulo++;
				agendarAjusteTitulo();
			}
			return;
		}
		double margem = 12.0;
		javafx.scene.Node ultimoEsquerdo = menuEsquerdo.getChildren().get(menuEsquerdo.getChildren().size() - 1);
		double esquerdaFim = container.sceneToLocal(ultimoEsquerdo.localToScene(ultimoEsquerdo.getBoundsInLocal())).getMaxX();
		double direitaInicio = largura;
		if (menuDireito != null && !menuDireito.getChildren().isEmpty()) {
			if (menuDireito.getWidth() <= 0) {
				if (tentativasAjusteTitulo < 5) {
					tentativasAjusteTitulo++;
					agendarAjusteTitulo();
				}
				return;
			}
			javafx.scene.Node primeiroDireito = menuDireito.getChildren().get(0);
			direitaInicio = container.sceneToLocal(primeiroDireito.localToScene(primeiroDireito.getBoundsInLocal())).getMinX();
			if (direitaInicio <= esquerdaFim) {
				if (tentativasAjusteTitulo < 5) {
					tentativasAjusteTitulo++;
					agendarAjusteTitulo();
				}
				return;
			}
		}
		tentativasAjusteTitulo = 0;
		double posicaoIdeal = (largura - tituloLargura) / 2.0;
		double posicao = posicaoIdeal;
		if (posicao < esquerdaFim + margem) {
			posicao = esquerdaFim + margem;
		}
		if (posicao + tituloLargura > direitaInicio - margem) {
			posicao = Math.max(esquerdaFim + margem, direitaInicio - margem - tituloLargura);
		}
		labelTitulo.setTranslateX(posicao - posicaoIdeal);
	}

	private void iniciarListagem() {
		clmCodigo.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, SimpleLongProperty>("codigo"));
		clmDescricao.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, SimpleStringProperty>("descricao"));
		clmFornecedor.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, SimpleStringProperty>("nomeFornecedor"));
		clmCustoMetal.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, Double>("custoMetal"));
		clmValorBruto.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, Double>("bruto"));
		clmValorMetal.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, Double>("valorMetal"));
		clmBanho.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, Double>("banho"));
		clmTotalCusto.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, Double>("totalCusto"));
		clmCustoGrama.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, Double>("custoGrama"));
		clmFat.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, Double>("fat"));
		clmPorcentagem.setCellValueFactory(new PropertyValueFactory<ProdutoTableView, Double>("porcentagem"));

		configurarColunaDecimal(clmCustoMetal);
		configurarColunaDecimal(clmValorBruto);
		configurarColunaDecimal(clmValorMetal);
		configurarColunaDecimal(clmBanho);
		configurarColunaDecimal(clmTotalCusto);
		configurarColunaDecimal(clmCustoGrama);
		configurarColunaDecimal(clmFat);
		configurarColunaDecimal(clmPorcentagem);
	}

	private void configurarColunaDecimal(TableColumn<ProdutoTableView, Double> coluna) {
		coluna.setCellFactory(col -> new TableCell<ProdutoTableView, Double>() {
			@Override
			protected void updateItem(Double item, boolean empty) {
				super.updateItem(item, empty);

				if (empty || item == null) {
					setText(null);
				} else {
					setText(String.format(java.util.Locale.ROOT, "%.2f", item).replace('.', ','));
				}
			}
		});
	}

}





















