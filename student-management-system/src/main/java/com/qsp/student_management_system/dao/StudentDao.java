package com.qsp.student_management_system.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.qsp.student_management_system.connection.GetConnection;
import com.qsp.student_management_system.entity.Student;

public class StudentDao {
	Connection con = GetConnection.getConnection();

	public boolean saveStudent(Student std) {

		String insertQuery = "INSERT INTO student VALUES(?,?,?,?,?)";

		try {
			PreparedStatement pstm = con.prepareStatement(insertQuery);

			// extarct value from student object by getter method then set value
			pstm.setInt(1, std.getSid());
			pstm.setString(2, std.getName());
			pstm.setInt(3, std.getAge());
			pstm.setString(4, std.getGender());
			pstm.setString(5, std.getEmail());

			int row = pstm.executeUpdate();
			return row > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	// Design a method to fetch all the record from database
	public List<Student> getAllStudent() {
		String selectQuery = "select * from student";
		List<Student> listStd = new ArrayList<Student>();

		try {
			PreparedStatement pstm = con.prepareStatement(selectQuery);

			ResultSet res = pstm.executeQuery();

			while (res.next()) {
				int sid = res.getInt("sid");
				String name = res.getString("name");
				int age = res.getInt("age");
				String gender = res.getString("gender");
				String email = res.getString("email");

				// bind this data into single object
				Student std = new Student();
				std.setSid(sid);
				std.setName(name);
				std.setAge(age);
				std.setGender(gender);
				std.setEmail(email);

				listStd.add(std);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return listStd;
	}

	public boolean deleteStudentByID(int sid) {
		String deleteQuery = "DELETE FROM student WHERE sid=?";

		try {
			PreparedStatement pstm = con.prepareStatement(deleteQuery);
			pstm.setInt(1, sid);

			int row = pstm.executeUpdate();

			return row > 0;
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public boolean updateStudentEmail(int sid, String email) {
		String updateQuery = "UPDATE student set email=? where sid=?";

		try {
			PreparedStatement pstm = con.prepareStatement(updateQuery);
			pstm.setInt(2, sid);
			pstm.setString(1, email);

			return pstm.executeUpdate() > 0;

		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	public Student getStudentById(int sid) {

		String sql = "select * from Student where sid=?";

		try {
			PreparedStatement pstm = con.prepareStatement(sql);
			pstm.setInt(1, sid);

			ResultSet rs = pstm.executeQuery();
			if (rs.next()) {
				Student student = new Student();
				student.setSid(rs.getInt("sid"));
				student.setName(rs.getString("name"));
				student.setAge(rs.getInt("age"));
				student.setGender(rs.getString("gender"));
				student.setEmail(rs.getString("email"));

				return student;
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}
		return null;
	}
}
