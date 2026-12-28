package com.hsc.cd.pojo;

import java.math.BigDecimal;
import java.util.List;

/** 学生个人成绩与统计。 */
public class PersonalStat {
    private BigDecimal avg;
    private int passCount;
    private int failCount;
    private int rank;
    private int studentCount;
    private List<Score> scores;

    public PersonalStat() {
    }

    public BigDecimal getAvg() { return avg; }
    public void setAvg(BigDecimal avg) { this.avg = avg; }

    public int getPassCount() { return passCount; }
    public void setPassCount(int passCount) { this.passCount = passCount; }

    public int getFailCount() { return failCount; }
    public void setFailCount(int failCount) { this.failCount = failCount; }

    public int getRank() { return rank; }
    public void setRank(int rank) { this.rank = rank; }

    public int getStudentCount() { return studentCount; }
    public void setStudentCount(int studentCount) { this.studentCount = studentCount; }

    public List<Score> getScores() { return scores; }
    public void setScores(List<Score> scores) { this.scores = scores; }
}
