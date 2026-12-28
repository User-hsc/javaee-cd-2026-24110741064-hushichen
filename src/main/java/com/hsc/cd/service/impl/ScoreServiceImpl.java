package com.hsc.cd.service.impl;

import com.hsc.cd.dao.ScoreDao;
import com.hsc.cd.dao.StudentDao;
import com.hsc.cd.dao.impl.ScoreDaoImpl;
import com.hsc.cd.dao.impl.StudentDaoImpl;
import com.hsc.cd.pojo.Score;
import com.hsc.cd.service.ServiceException;
import com.hsc.cd.service.ScoreService;

import java.math.BigDecimal;
import java.util.List;

public class ScoreServiceImpl implements ScoreService {

    private final ScoreDao scoreDao = new ScoreDaoImpl();
    private final StudentDao studentDao = new StudentDaoImpl();

    @Override
    public List<Score> list(String studentNo, String subject, String className) {
        return scoreDao.list(studentNo, subject, className);
    }

    @Override
    public List<Score> listByStudent(Long studentId) {
        return scoreDao.listByStudent(studentId);
    }

    @Override
    public Score get(Long id) {
        Score score = scoreDao.findById(id);
        if (score == null) {
            throw new ServiceException("成绩记录不存在");
        }
        return score;
    }

    @Override
    public void add(Score score) {
        validate(score, false);
        if (scoreDao.existsStudentSubject(score.getStudentId(), score.getSubject().trim())) {
            throw new ServiceException("该生此科目成绩已录入，不能重复");
        }
        score.setSubject(score.getSubject().trim());
        scoreDao.insert(score);
    }

    @Override
    public void update(Score score) {
        validate(score, true);
        if (score.getId() == null) {
            throw new ServiceException("缺少成绩 ID");
        }
        if (scoreDao.existsStudentSubjectExceptId(score.getStudentId(), score.getSubject().trim(), score.getId())) {
            throw new ServiceException("该生此科目成绩已存在");
        }
        score.setSubject(score.getSubject().trim());
        scoreDao.update(score);
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            throw new ServiceException("缺少成绩 ID");
        }
        scoreDao.delete(id);
    }

    private void validate(Score score, boolean isUpdate) {
        if (score.getStudentId() == null) {
            throw new ServiceException("请选择学生");
        }
        if (studentDao.findById(score.getStudentId()) == null) {
            throw new ServiceException("所选学生不存在");
        }
        if (score.getSubject() == null || score.getSubject().trim().isEmpty()) {
            throw new ServiceException("科目不能为空");
        }
        if (score.getScore() == null) {
            throw new ServiceException("分数不能为空");
        }
        BigDecimal s = score.getScore();
        if (s.compareTo(BigDecimal.ZERO) < 0 || s.compareTo(new BigDecimal("100")) > 0) {
            throw new ServiceException("分数须在 0~100 之间");
        }
        if (!isUpdate) {
            // 新增场景无需额外处理，保留分支以便扩展
        }
    }
}
