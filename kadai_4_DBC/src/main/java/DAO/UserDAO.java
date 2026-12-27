package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Beans.User;

public class UserDAO extends DAO {
	
	
	// select を実行するメソッド
	public List<User> select() throws Exception{
		
		// データベース接続する
		Connection connection = getConnection();
		// 実行するSQLを作成する
		String sql = "SELECT * FROM user";
		// ステートメントを取得する
		PreparedStatement statement = connection.prepareStatement(sql);
		// SQLを実行する
		ResultSet rs = statement.executeQuery();
		// 検索結果を受け取り1行ずつ読み込む
		List<User> resultList = new ArrayList<>();
		
		// rsにデータがある間処理を繰り返す
		// 今回はwhile文を使っているが拡張for文でもよい
		while(rs.next()) { // 次にデータがあるか確認するメソッド
			// 検索結果1レコードの内容を取得しJavaBeansに格納する
			User u = new User();
			u.setUser_id(rs.getString("uid"));
			u.setUser_password(rs.getString("password"));
			u.setUser_nickname(rs.getString("uname"));
			u.setUser_age(rs.getInt("age"));
			u.setUser_mail(rs.getString("umail"));
			
			// 検索結果をListへ格納
			resultList.add(u);
		}
		return resultList;
	}
	
	
	// insert を実行するメソッド
	public void insert(User u) throws Exception{
		// データベースを接続する
		Connection connection = getConnection();
		// 実行するSQLを作成する
		String sql = "INSERT INTO user VALUES (?, ?, ?, ?, ?)";
		// ステートメントを取得する
		PreparedStatement statmement = connection.prepareStatement(sql);
		// ステートメントのプレースホルダーに変数を格納する
		statmement.setString(1, u.getUser_id());
		statmement.setString(2, u.getUser_password());
		statmement.setString(3, u.getUser_nickname());
		statmement.setInt(4, u.getUser_age());
		statmement.setString(5, u.getUser_mail());

		// SQLを実行し完了件数を取得する
		int count = statmement.executeUpdate(); // データの更新、追加の時に使用する
		System.out.println("１レコード追加：" + count);
		
		// トランザクションをコミックする
		connection.commit();
		
	}
	
	// update を実行するメソッド
	public int update(User u) throws Exception{
		// データベースを接続する
		Connection connection = getConnection();
		// 実行するSQLを作成する
		String sql = "UPDATE user SET password = ?, uname = ?, age = ?, umail = ? WHERE uid = ?";
		// ステートメントを取得する
		PreparedStatement statmement = connection.prepareStatement(sql);
		// ステートメントのプレースホルダーに変数を格納する
		statmement.setString(1, u.getUser_password());
		statmement.setString(2, u.getUser_nickname());
		statmement.setInt(3, u.getUser_age());
		statmement.setString(4, u.getUser_mail());
		statmement.setString(5, u.getUser_id());
		// SQLを実行し完了件数を取得する
		int count = statmement.executeUpdate(); // データの更新、追加の時に使用する
		System.out.println("１レコード更新：" + count);
		
		// トランザクションをコミックする
		connection.commit();
		
		return count;
		
	}
	
	// delete を実行するメソッド
	public void delete(String uid) throws Exception{
		
		// データベース接続する
		Connection conenection = getConnection();
		// 実行するSQLを作成する
		String sql = "DELETE FROM user WHERE uid = ?";
		// ステートメントを取得する
		PreparedStatement statement = connection.prepareStatement(sql);
		// ステートメントのプレースホルダーに変数を格納する
		statement.setString(1, uid); // 何番目の？に値を代入する
		// SQLを実行する 削除する場合もexecuteUpdateを使う
		int count = statement.executeUpdate();
		System.out.println("1レコード削除：" + count);
		
		// トランザクションをコミットする
		connection.commit();

	}

}
