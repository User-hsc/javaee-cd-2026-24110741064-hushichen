package com.hsc.cd.dao.impl;

import com.hsc.cd.dao.ScoreDao;
import com.hsc.cd.pojo.Score;
import com.hsc.cd.pojo.SubjectStat;
import com.hsc.cd.util.DBUtil;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScoreDaoImpl implements ScoreDao {

    private static final String BASE_SELECT =
            "SELECT s.id, s.student_id, s.subject, s.score, s.teacher_id, s.create_time, s.update_time, " +
            "st.student_no, st.name AS student_name, u.real_name AS teacher_name " +
            "FROM score s " +
            "LEFT JOIN student st ON s.student_id = st.id " +
            "LEFT JOIN sys_user u ON s.teacher_id = u.id ";

    @Override
    public List<Score> list(String studentNo, String subject, String className) {
        StringBuilder sql = new StringBuilder(BASE_SELECT + "WHERE 1=1");
        List<String> params = new ArrayList<>();
        if (isNotBlank(studentNo)) { sql.append(" AND st.student_no LIKE ?"); params.add("%" + studentNo.trim() + "%"); }
        if (isNotBlank(subject)) { sql.append(" AND s.subject LIKE ?"); params.add("%" + subject.trim() + "%"); }
        if (isNotBlank(className)) { sql.append(" AND st.class_name LIKE ?"); params.add("%" + className.trim() + "%"); }
        sql.append(" ORDER BY st.student_no, s.subject");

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
            List<Score> list = new ArrayList<>();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("查询成绩列表失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    @Override
    public List<Score> listByStudent(Long studentId) {
        String sql = BASE_SELECT + "WHERE s.student_id = ? ORDER BY s.subject";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, studentId);
            rs = ps.executeQuery();
            List<Score> list = new ArrayList<>();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("查询本人成绩失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    @Override
    public Score findById(Long id) {
        String sql = BASE_SELECT + "WHERE s.id = ?";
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
            throw new RuntimeException("查询成绩失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    @Override
    public boolean existsStudentSubject(Long studentId, String subject) {
        String sql = "SELECT COUNT(*) FROM score WHERE student_id = ? AND subject = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, studentId);
            ps.setString(2, subject);
            rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        } catch (SQLException e) {
            throw new RuntimeException("成绩查重失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    @Override
    public boolean existsStudentSubjectExceptId(Long studentId, String subject, Long scoreId) {
        String sql = "SELECT COUNT(*) FROM score WHERE student_id = ? AND subject = ? AND id <> ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, studentId);
            ps.setString(2, subject);
            ps.setLong(3, scoreId);
            rs = ps.executeQuery();
            return rs.next() && rs.getInt(1) > 0;
        } catch (SQLException e) {
            throw new RuntimeException("成绩查重失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    @Override
    public void insert(Score score) {
        String sql = "INSERT INTO score (student_id, subject, score, teacher_id) VALUES (?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, score.getStudentId());
            ps.setString(2, score.getSubject());
            ps.setBigDecimal(3, score.getScore());
            if (score.getTeacherId() == null) {
                ps.setNull(4, java.sql.Types.BIGINT);
            } else {
                ps.setLong(4, score.getTeacherId());
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("录入成绩失败", e);
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    @Override
    public void update(Score score) {
        String sql = "UPDATE score SET student_id = ?, subject = ?, score = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, score.getStudentId());
            ps.setString(2, score.getSubject());
            ps.setBigDecimal(3, score.getScore());
            ps.setLong(4, score.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("更新成绩失败", e);
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    @Override
    public void delete(Long id) {
        String sql = "DELETE FROM score WHERE id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("删除成绩失败", e);
        } finally {
            DBUtil.close(conn, ps);
        }
    }

    @Override
    public int countByStudent(Long studentId) {
        String sql = "SELECT COUNT(*) FROM score WHERE student_id = ?";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            ps.setLong(1, studentId);
            rs = ps.executeQuery();
            return rs.next() ? rs.getInt(1) : 0;
        } catch (SQLException e) {
            throw new RuntimeException("统计学生成绩条数失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    @Override
    public List<SubjectStat> statBySubject() {
        String sql = "SELECT subject, COUNT(*) AS cnt, AVG(score) AS avg_score, " +
                "SUM(CASE WHEN score >= 60 THEN 1 ELSE 0 END) AS pass_cnt, " +
                "MAX(score) AS max_score, MIN(score) AS min_score " +
                "FROM score GROUP BY subject ORDER BY subject";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<SubjectStat> list = new ArrayList<>();
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                SubjectStat stat = new SubjectStat();
                int cnt = rs.getInt("cnt");
                int pass = rs.getInt("pass_cnt");
                stat.setSubject(rs.getString("subject"));
                stat.setCount(cnt);
                stat.setAvg(rs.getBigDecimal("avg_score").setScale(2, RoundingMode.HALF_UP));
                stat.setPassCount(pass);
                stat.setFailCount(cnt - pass);
                stat.setMax(rs.getBigDecimal("max_score"));
                stat.setMin(rs.getBigDecimal("min_score"));
                double rate = cnt == 0 ? 0 : pass * 100.0 / cnt;
                stat.setPassRate(String.format("%.1f", rate) + "%");
                list.add(stat);
            }
            return list;
        } catch (SQLException e) {
            throw new RuntimeException("科目统计失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    @Override
    public Map<Long, Double> avgByStudent() {
        String sql = "SELECT student_id, AVG(score) AS avg_score FROM score GROUP BY student_id";
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Map<Long, Double> map = new HashMap<>();
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                map.put(rs.getLong("student_id"), rs.getDouble("avg_score"));
            }
            return map;
        } catch (SQLException e) {
            throw new RuntimeException("个人平均分统计失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
    }

    private Score mapRow(ResultSet rs) throws SQLException {
        Score s = new Score();
        s.setId(rs.getLong("id"));
        s.setStudentId(rs.getLong("student_id"));
        s.setSubject(rs.getString("subject"));
        BigDecimal score = rs.getBigDecimal("score");
        s.setScore(score);
        long tid = rs.getLong("teacher_id");
        s.setTeacherId(rs.getObject("teacher_id") == null ? null : tid);
        s.setCreateTime(rs.getString("create_time"));
        s.setUpdateTime(rs.getString("update_time"));
        s.setStudentNo(rs.getString("student_no"));
        s.setStudentName(rs.getString("student_name"));
        s.setTeacherName(rs.getString("teacher_name"));
        return s;
    }

    private boolean isNotBlank(String s) {
        return s != null && !s.trim().isEmpty();
    }
}
