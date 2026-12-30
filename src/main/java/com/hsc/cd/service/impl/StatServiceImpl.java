package com.hsc.cd.service.impl;

import com.hsc.cd.dao.ScoreDao;
import com.hsc.cd.dao.impl.ScoreDaoImpl;
import com.hsc.cd.pojo.PersonalStat;
import com.hsc.cd.pojo.Score;
import com.hsc.cd.pojo.SubjectStat;
import com.hsc.cd.service.StatService;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatServiceImpl implements StatService {

    private final ScoreDao scoreDao = new ScoreDaoImpl();

    @Override
    public List<SubjectStat> subjectStats() {
        return scoreDao.statBySubject();
    }

    @Override
    public PersonalStat personalStat(Long studentId) {
        PersonalStat stat = new PersonalStat();
        List<Score> scores = scoreDao.listByStudent(studentId);
        stat.setScores(scores);

        int pass = 0;
        BigDecimal total = BigDecimal.ZERO;
        for (Score s : scores) {
            total = total.add(s.getScore());
            if (s.getScore().compareTo(new BigDecimal("60")) >= 0) {
                pass++;
            }
        }
        stat.setPassCount(pass);
        stat.setFailCount(scores.size() - pass);

        BigDecimal avg = scores.isEmpty() ? BigDecimal.ZERO
                : total.divide(BigDecimal.valueOf(scores.size()), 2, RoundingMode.HALF_UP);
        stat.setAvg(avg);

        Map<Long, Double> avgMap = scoreDao.avgByStudent();
        stat.setStudentCount(avgMap.size());
        stat.setRank(rankOf(avgMap, studentId));
        return stat;
    }

    @Override
    public List<Score> failList() {
        List<Score> all = scoreDao.list(null, null, null);
        List<Score> fails = new ArrayList<>();
        for (Score s : all) {
            if (s.getScore().compareTo(new BigDecimal("60")) < 0) {
                fails.add(s);
            }
        }
        return fails;
    }

    @Override
    public Map<String, Object> overallStat() {
        List<Score> all = scoreDao.list(null, null, null);
        Map<String, Object> result = new HashMap<>();
        BigDecimal total = BigDecimal.ZERO;
        int pass = 0;
        for (Score s : all) {
            total = total.add(s.getScore());
            if (s.getScore().compareTo(new BigDecimal("60")) >= 0) {
                pass++;
            }
        }
        int count = all.size();
        BigDecimal avg = count == 0 ? BigDecimal.ZERO
                : total.divide(BigDecimal.valueOf(count), 2, RoundingMode.HALF_UP);
        String passRate = count == 0 ? "0.0%" : String.format("%.1f", pass * 100.0 / count) + "%";
        result.put("avg", avg);
        result.put("passRate", passRate);
        result.put("count", count);
        return result;
    }

    /**
     * 标准并列排名：排名 = 平均分严格高于本人的人数 + 1；同分同名次，其后名次跳号。
     * 本人无成绩（不在平均分映射中）时返回 0。
     */
    private int rankOf(Map<Long, Double> avgMap, Long studentId) {
        Double myAvg = avgMap.get(studentId);
        if (myAvg == null) {
            return 0;
        }
        int higher = 0;
        for (Double avg : avgMap.values()) {
            if (avg > myAvg) {
                higher++;
            }
        }
        return higher + 1;
    }
}
