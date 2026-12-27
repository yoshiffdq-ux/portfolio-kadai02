package DAO;

import java.sql.Connection;
import java.sql.SQLException;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

public class DAO implements AutoCloseable{
	
	protected Connection connection = null;
	
	// DB接続のテンプレート
	// 共通DAOはDB接続の処理のみ記述する
	/* データベース接続を取得する*/
	public Connection getConnection() throws Exception{
		try {
			// DB接続を取得。取得済なら既存接続を利用し未取得なら新たにコンテナから取得する
			// 接続がnullか、接続が閉じられているか判定する
			if(connection == null || connection.isClosed()) {
			
				// 名前を解決する初期コンテキストを取得する
				InitialContext context = new InitialContext();
				// データソース（データ格納用の機構）をコンテキストから主参照する
				DataSource ds =
					(DataSource) context.lookup("java:comp/env/jdbc/localDB");
				// データベース接続を取得する
				connection = ds.getConnection();
			
			}
		}catch(NamingException|SQLException e) {
			// 例外発生時は connection = nullにし例外はそのまま送出する。
			e.printStackTrace();
			connection = null;
			throw e;
		}
		return connection;
	}
	
	// AutoCloseableを継承しているのでcloseメソッドをオーバーライドしている
	/* 接続を閉じる*/
	@Override
	public void close() {
		try {
			connection.close();
		} catch(SQLException e) {
			e.printStackTrace();
		}finally{
			connection = null;
		}
	}


}
