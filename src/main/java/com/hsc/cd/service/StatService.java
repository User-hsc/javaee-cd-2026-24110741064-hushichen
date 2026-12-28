package com.hsc.cd.service;

import com.hsc.cd.pojo.PersonalStat;
import com.hsc.cd.pojo.Score;
import com.hsc.cd.pojo.SubjectStat;

import java.util.List;
import java.util.Map;

/** 统计业务接口。 */
public interface StatService {

    /** 按科目统计列表。 */
    List<SubjectStat> subjectStats();

    /** 学生个人成绩、个人统计与班级排名。 */
    PersonalStat personalStat(Long studentId);

    /** 不及格预警名单（分数 < 60 的成绩记录）。 */
    List<Score> failList();

    /** 班级整体统计：avg 平均分、passRate 及格率、count 参考人次。 */
    Map<String, Object> overallStat();
}
