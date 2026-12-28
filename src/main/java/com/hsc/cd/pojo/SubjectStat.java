package com.hsc.cd.pojo;

import java.math.BigDecimal;

/** 科目成绩统计结果。 */
public class SubjectStat {
    private String subject;
    private int count;
    private BigDecimal avg;
    private int passCount;
    private int failCount;
    private String passRate;
    private BigDecimal max;
    private BigDecimal min;

    public SubjectStat() {
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public int getCount() { return count; }
    public void setCount(int count) { this.count = count; }

    public BigDecimal getAvg() { return avg; }
    public void setAvg(BigDecimal avg) { this.avg = avg; }

    public int getPassCount() { return passCount; }
    public void setPassCount(int passCount) { this.passCount = passCount; }

    public int getFailCount() { return failCount; }
    public void setFailCount(int failCount) { this.failCount = failCount; }

    public String getPassRate() { return passRate; }
    public void setPassRate(String passRate) { this.passRate = passRate; }

    public BigDecimal getMax() { return max; }
    public void setMax(BigDecimal max) { this.max = max; }

    public BigDecimal getMin() { return min; }
    public void setMin(BigDecimal min) { this.min = min; }
}
