package com.hsc.cd.service;

import com.hsc.cd.pojo.Score;

import java.util.List;

/** 成绩业务接口。 */
public interface ScoreService {

    List<Score> list(String studentNo, String subject, String className);

    List<Score> listByStudent(Long studentId);

    Score get(Long id);

    void add(Score score);

    void update(Score score);

    void delete(Long id);
}
