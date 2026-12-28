package com.hsc.cd.dao.impl;

import com.hsc.cd.dao.StudentDao;
import com.hsc.cd.pojo.Student;
import com.hsc.cd.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDaoImpl implements StudentDao {

    @Override
    public List<Student> list(String studentNo, String name, String className) {
        StringBuilder sql = new StringBuilder("SELECT id, student_no, name, class_name, gender FROM student WHERE 1=1");
        List<String> params = new ArrayList<>();
        if (isNotBlank(studentNo)) { sql.append(" AND student_no LIKE ?"); params.add("%" + studentNo.trim() + "%"); }
        if (isNotBlank(name)) { sql.append(" AND name LIKE ?"); params.add("%" + name.trim() + "%"); }
        if (isNotBlank(className)) { sql.append(" AND class_name LIKE ?"); params.add("%" + className.trim() + "%"); }
        sql.append(" ORDER BY student_no");

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql.toString());
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }
            rs = ps.executeQuery();
            List<Student> list = new ArrayList<>();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("查询学生列表失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    @Override
    public Student findById(Long id) {
        String sql = "SELECT id, student_no, name, class_name, gender FROM student WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            rs = ps.executeQuery();
            return rs.next() ? mapRow(rs) : null;
        } catch (SQLException e) {
            throw new RuntimeException("查询学生失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    @Override
    public boolean existsByNo(String studentNo) {
        return countByNo(studentNo, null) > 0;
    }

    @Override
    public boolean existsByNoExceptId(String studentNo, Long id) {
        return countByNo(studentNo, id) > 0;
    }

    private int countByNo(String studentNo, Long excludeId) {
        String sql = excludeId == null
                ? "SELECT COUNT(*) FROM student WHERE student_no = ?"
                : "SELECT COUNT(*) FROM student WHERE student_no = ? AND id <> ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, studentNo);
            if (excludeId != null) {
                ps.setLong(2, excludeId);
            }
            rs = ps.executeQuery();
            return rs.next() ? rs.getInt(1) : 0;
        } catch (SQLException e) {
            throw new RuntimeException("学号查重失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    @Override
    public void insert(Student student) {
        String sql = "INSERT INTO student (student_no, name, class_name, gender) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, student.getStudentNo());
            ps.setString(2, student.getName());
            ps.setString(3, student.getClassName());
            ps.setString(4, student.getGender());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("新增学生失败", e);
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    @Override
    public void update(Student student) {
        String sql = "UPDATE student SET student_no = ?, name = ?, class_name = ?, gender = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setString(1, student.getStudentNo());
            ps.setString(2, student.getName());
            ps.setString(3, student.getClassName());
            ps.setString(4, student.getGender());
            ps.setLong(5, student.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("更新学生失败", e);
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM student WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("删除学生失败", e);
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    private Student mapRow(ResultSet rs) throws SQLException {
        Student s = new Student();
        s.setId(rs.getLong("id"));
        s.setStudentNo(rs.getString("student_no"));
        s.setName(rs.getString("name"));
        s.setClassName(rs.getString("class_name"));
        s.setGender(rs.getString("gender"));
        return s;
    }

    private boolean isNotBlank(String s) {
        return s != null && !s.trim().isEmpty();
    }
}
