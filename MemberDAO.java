package libary;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MemberDAO {
    static void addMember(Member member) {

            String SQL = "INSERT into members (name,email) values(?,?)";

            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement psmt = conn.prepareStatement(SQL)) {
                psmt.setString(1, member.getName());
                psmt.setString(2, member.getEmail());
                psmt.executeUpdate();

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

    }
    static  Member findById(int id){
        String SQL = "SELECT id,name,email from members where id =?";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement psmt = conn.prepareStatement(SQL)){
            psmt.setInt(1,id);

            try(ResultSet rs = psmt.executeQuery()){
                if(rs.next()){
                    return new Member(
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getInt("id")
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }
    static ArrayList<Member> getAllMembers(){
        ArrayList<Member>list = new ArrayList<>();
        String SQL = "select id,name,email from members ";

        try(Connection conn = DBConnection.getConnection();
        PreparedStatement psmt = conn.prepareStatement(SQL)){

            try(ResultSet rs = psmt.executeQuery()){
                while(rs.next()){
                    Member member = new Member(
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getInt("id")
                    );
                    list.add(member);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
    static boolean updateMember(Member member) {
        String SQL = "UPDATE members SET name = ?, email = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psmt = conn.prepareStatement(SQL)) {

            psmt.setString(1, member.getName());
            psmt.setString(2, member.getEmail());
            psmt.setInt(3, member.getId());

            return psmt.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    static boolean deleteMember(int id) {
        String SQL = "DELETE FROM members WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement psmt = conn.prepareStatement(SQL)) {

            psmt.setInt(1, id);
            return psmt.executeUpdate() == 1;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
