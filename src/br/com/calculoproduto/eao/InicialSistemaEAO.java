package br.com.calculoproduto.eao;

import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;

import br.com.calculoproduto.Main;
import br.com.calculoproduto.entity.Autenticacao;

public class InicialSistemaEAO {

	public void criarTabelasSistema() {
		Session session = new Main().getSession();
		session.beginTransaction();

		SQLQuery queryCreateAutenticacao = session.createSQLQuery("CREATE TABLE IF NOT EXISTS Autenticacao ( idAutenticacao INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,  SENHA VARCHAR(200) NOT NULL); ");
		queryCreateAutenticacao.executeUpdate();

		Query queryFindAutenticacao = session.createQuery("from Autenticacao where idAutenticacao = 1");
		Autenticacao autenticacao = (Autenticacao) queryFindAutenticacao.uniqueResult();

		if (autenticacao == null) {
			SQLQuery queryInsertAutenticacao = session.createSQLQuery("insert into autenticacao values (1, '8C6976E5B5410415BDE908BD4DEE15DFB167A9C873FC4BB8A81F6F2AB448A918')");
			queryInsertAutenticacao.executeUpdate();
		}

		SQLQuery queryCreateFornecedor = session.createSQLQuery(" CREATE TABLE IF NOT EXISTS Fornecedor (  idFornecedor    \tINTEGER   PRIMARY KEY AUTOINCREMENT NOT NULL, \tCODIGO              NUMERIC(18)      NULL,  NOME          \t\tVARCHAR(200) \t NULL, \tENDERECO            VARCHAR(200)     NULL, \tCIDADE         \t\tVARCHAR(200)     NULL, \tCNPJ          \t\tVARCHAR(200)     NULL, \tINSCRICAOESTADUAL   VARCHAR(200)     NULL   ) ");
		queryCreateFornecedor.executeUpdate();

		SQLQuery queryCreateProduto = session.createSQLQuery(" CREATE TABLE IF NOT EXISTS Produto (    idProduto    \t   INTEGER   PRIMARY KEY AUTOINCREMENT NOT NULL,    CODIGO              NUMERIC(18)      NULL,    DESCRICAO           VARCHAR(200)     NULL,    TEOR                NUMERIC(18)      NULL,    KILO                NUMERIC(18,5)    NULL,    CUSTOBANHO          NUMERIC(18,5)    NULL,    PRECOMETAL           NUMERIC(18,5)    NULL,    PESO                NUMERIC(18,5)    NULL,    ACESSORIO           NUMERIC(18,5)    NULL,    SOLTA               NUMERIC(18,5)    NULL,    FAT                 NUMERIC(18,5)    NULL,\t   idFornecedor\t\t   NUMERIC(18)      NULL,    FOREIGN KEY (idFornecedor) REFERENCES Fornecedor(idFornecedor)  ) ");
		queryCreateProduto.executeUpdate();
		
		SQLQuery queryColunaFat = session.createSQLQuery("SELECT COUNT(*) FROM pragma_table_info('Produto') WHERE name = 'FAT'");
		Number quantidadeColunaFat = (Number) queryColunaFat.uniqueResult();
		
		if (quantidadeColunaFat == null || quantidadeColunaFat.intValue() == 0) {
			session.createSQLQuery("ALTER TABLE Produto ADD COLUMN FAT NUMERIC(18,5) NULL").executeUpdate();
		}

		SQLQuery queryCreateImagemProduto = session.createSQLQuery(" CREATE TABLE IF NOT EXISTS ImagemProduto (  idImagemProduto     INTEGER   PRIMARY KEY AUTOINCREMENT NOT NULL, \tidProduto\t\t\tNUMERIC(18)   NOT NULL, \timagem   \t\t\tBLOB         NOT NULL,  FOREIGN KEY (idProduto) REFERENCES Produto(idProduto)  ) ");
		queryCreateImagemProduto.executeUpdate();

		session.getTransaction().commit();
		session.close();
	}

}
