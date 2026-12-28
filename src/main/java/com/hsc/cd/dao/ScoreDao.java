package com.hsc.cd.dao;

import com.hsc.cd.pojo.Score;
import com.hsc.cd.pojo.SubjectStat;

import java.util.List;
import java.util.Map;

/** 成绩数据访问接口。 */
public interface ScoreDao {

    /** 教师侧成绩列表，联表学生，按学号/科目/班级筛选。 */
    List<Score> list(String studentNo, String subject, String className);

    /** 按学生 ID 查本人成绩。 */
    List<Score> listByStudent(Long studentId);

    Score findById(Long id);

    boolean existsStudentSubject(Long studentId, String subject);

    boolean existsStudentSubjectExceptId(Long studentId, String subject, Long scoreId);

    void insert(Score score);

    void update(Score score);

    void delete(Long id);

    /** 某学生的成绩条数（删除学生前判断是否有关联成绩）。 */
    int countByStudent(Long studentId);

    /** 按科目统计：人数、平均分、及格/不及格人数、最高、最低。 */
    List<SubjectStat> statBySubject();

    /** 每个学生的个人平均分，用于班级排名。key=studentId。 */
    Map<Long, Double> avgByStudent();
}
