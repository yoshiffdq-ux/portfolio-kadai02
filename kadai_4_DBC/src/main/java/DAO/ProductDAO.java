package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Beans.Product;

public class ProductDAO extends DAO {
	
	
	// select を実行するメソッド
	public List<Product> select() throws Exception{
		
		// データベース接続する
		Connection connection = getConnection();
		// 実行するSQLを作成する
		String sql = "SELECT * FROM product";
		// ステートメントを取得する
		PreparedStatement statement = connection.prepareStatement(sql);
		// SQLを実行する
		ResultSet rs = statement.executeQuery();
		// 検索結果を受け取り1行ずつ読み込む
		List<Product> resultList = new ArrayList<>();
		
		// rsにデータがある間処理を繰り返す
		// 今回はwhile文を使っているが拡張for文でもよい
		while(rs.next()) { // 次にデータがあるか確認するメソッド
			// 検索結果1レコードの内容を取得しJavaBeansに格納する
			Product pr = new Product();
			pr.setProduct_name(rs.getString("pname"));
			pr.setProduct_code(rs.getString("pid"));
			pr.setPrice(rs.getInt("price"));
			pr.setProduct_maker(rs.getString("pmaker"));
			pr.setSize(rs.getString("size"));
			pr.setBonus(Integer.parseInt(rs.getString("bonus")));
			pr.setSeller(rs.getString("seller"));
			
			// 検索結果をListへ格納
			resultList.add(pr);
		}
		return resultList;
	}
	
	// リクエストされたpidの情報からselect を実行するメソッド
	public List<Product> selectPid(String pid) throws Exception{
		
		// データベース接続する
		Connection connection = getConnection();
		// 実行するSQLを作成する
		String sql = "SELECT * FROM product WHERE pid = ?";
		// ステートメントを取得する
		PreparedStatement statement = connection.prepareStatement(sql);
		
		// ステートメントのプレースホルダーに変数を格納する
		statement.setString(1, pid);

		// SQLを実行する
		ResultSet rs = statement.executeQuery();

		// 検索結果を受け取り1行ずつ読み込む
		List<Product> resultList = new ArrayList<>();
		
		// rsにデータがある間処理を繰り返す
		// 今回はwhile文を使っているが拡張for文でもよい
		while(rs.next()) { // 次にデータがあるか確認するメソッド
			// 検索結果1レコードの内容を取得しJavaBeansに格納する
			Product pr = new Product();
			pr.setProduct_name(rs.getString("pname"));
			pr.setProduct_code(rs.getString("pid"));
			pr.setPrice(rs.getInt("price"));
			pr.setProduct_maker(rs.getString("pmaker"));
			pr.setSize(rs.getString("size"));
			pr.setBonus(Integer.parseInt(rs.getString("bonus")));
			pr.setSeller(rs.getString("seller"));
			
			// 検索結果をListへ格納
			resultList.add(pr);
		}
		return resultList;
	}

	
	
	// insert を実行するメソッド
	public void insert(Product pr) throws Exception{
		// データベースを接続する
		Connection connection = getConnection();
		// 実行するSQLを作成する
		String sql = "INSERT INTO product VALUES (?, ?, ?, ?, ?, ?, ?)";
		// ステートメントを取得する
		PreparedStatement statement = connection.prepareStatement(sql);
		// ステートメントのプレースホルダーに変数を格納する
		statement.setString(1, pr.getProduct_code());
		statement.setString(2, pr.getProduct_name());
		statement.setInt(3, pr.getPrice());
		statement.setString(4, pr.getProduct_maker());
		statement.setString(5, pr.getSize());
		statement.setInt(6, pr.getBonus());
		statement.setString(7, pr.getSeller());
		// SQLを実行し完了件数を取得する
		int count = statement.executeUpdate(); // データの更新、追加の時に使用する
		System.out.println("１レコード追加：" + count);
		
		// トランザクションをコミックする
		connection.commit();
		
	}

	// update を実行するメソッド
	public int update(Product pr) throws Exception{
		// データベースを接続する
		Connection connection = getConnection();
		// 実行するSQLを作成する
		String sql = "UPDATE product SET pname = ?, price = ?, pmaker = ?, size = ?, bonus = ?, seller = ? WHERE pid = ?";
		// ステートメントを取得する
		PreparedStatement statement = connection.prepareStatement(sql);
		// ステートメントのプレースホルダーに変数を格納する
		statement.setString(1, pr.getProduct_name());
		statement.setInt(2, pr.getPrice());
		statement.setString(3, pr.getProduct_maker());
		statement.setString(4, pr.getSize());
		statement.setInt(5, pr.getBonus());
		statement.setString(6, pr.getSeller());
		statement.setString(7, pr.getProduct_code());
		// SQLを実行し完了件数を取得する
		int count = statement.executeUpdate(); // データの更新、追加の時に使用する
		System.out.println("１レコード更新：" + count);
		
		// トランザクションをコミックする
		connection.commit();
		
		return count;
		
		
	}

	// delete を実行するメソッド
	public int delete(String pid) throws Exception{
		
		// データベース接続する
		Connection conenection = getConnection();
		// 実行するSQLを作成する
		String sql = "DELETE FROM product WHERE pid = ?";
		// ステートメントを取得する
		PreparedStatement statement = connection.prepareStatement(sql);
		// ステートメントのプレースホルダーに変数を格納する
		statement.setString(1, pid); // 何番目の？に値を代入する
		// SQLを実行する 削除する場合もexecuteUpdateを使う
		int count = statement.executeUpdate();
		System.out.println("1レコード削除：" + count);
		
		// トランザクションをコミットする
		connection.commit();
		
		return count;

	}

}
