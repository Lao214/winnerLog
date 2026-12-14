package com.example.winnerLogBackend.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Schema(description = "单场比赛胜平负概率与期望ROI智能测算结果")
public class HandicapMatchSimulationVO {

    @Schema(description = "匹配到的历史样本总场数", example = "14")
    private Integer sampleCount;

    @Schema(description = "匹配的赔率区间描述", example = "1.45 ~ 1.65 (基准让球胜赔 1.55 ± 0.10)")
    private String oddsRangeDesc;

    @Schema(description = "样本最低赔率", example = "1.45")
    private BigDecimal minOdds;

    @Schema(description = "样本最高赔率", example = "1.65")
    private BigDecimal maxOdds;

    @Schema(description = "赛制类型", example = "LEAGUE")
    private String matchSystem;

    @Schema(description = "赛制类型中文说明", example = "联赛积分制")
    private String matchSystemDesc;

    @Schema(description = "让球方 (HOME/AWAY)", example = "HOME")
    private String handicapSide;

    @Schema(description = "让球方中文说明", example = "主让")
    private String handicapSideDesc;

    @Schema(description = "基准让球胜赔", example = "1.55")
    private BigDecimal targetOdds;

    @Schema(description = "容差步幅", example = "0.10")
    private BigDecimal tolerance;

    @Schema(description = "样本数量限制 (100/200/null表示全部)", example = "100")
    private Integer sampleLimit;

    @Schema(description = "是否启用更精样本查找 (三赔共同匹配)", example = "false")
    private Boolean preciseMatch;

    @Schema(description = "输入的主胜赔率", example = "1.55")
    private BigDecimal inputHomeWinOdds;

    @Schema(description = "输入的平局赔率", example = "3.80")
    private BigDecimal inputDrawOdds;

    @Schema(description = "输入的客胜赔率", example = "5.20")
    private BigDecimal inputAwayWinOdds;

    // ==================== 概率与场次统计 ====================

    @Schema(description = "主胜打出概率(%)", example = "64.29")
    private BigDecimal homeWinProb;

    @Schema(description = "平局打出概率(%)", example = "21.43")
    private BigDecimal drawProb;

    @Schema(description = "客胜打出概率(%)", example = "14.28")
    private BigDecimal awayWinProb;

    @Schema(description = "穿盘概率(%)", example = "42.86")
    private BigDecimal breakProb;

    @Schema(description = "主胜场次", example = "9")
    private Integer homeWinCount;

    @Schema(description = "平局场次", example = "3")
    private Integer drawCount;

    @Schema(description = "客胜场次", example = "2")
    private Integer awayWinCount;

    @Schema(description = "穿盘场次", example = "6")
    private Integer breakCount;

    // ==================== 期望 ROI 投资回报率 ====================

    @Schema(description = "主胜期望ROI(%) 公式: (P(主胜) * 主胜赔 - 1) * 100", example = "-0.35")
    private BigDecimal homeWinRoi;

    @Schema(description = "平局期望ROI(%) 公式: (P(平局) * 平赔 - 1) * 100", example = "-18.57")
    private BigDecimal drawRoi;

    @Schema(description = "客胜期望ROI(%) 公式: (P(客胜) * 客胜赔 - 1) * 100", example = "-25.74")
    private BigDecimal awayWinRoi;

    // ==================== 智能决策与策略推荐 ====================

    @Schema(description = "最优期望选项 (HOME_WIN/DRAW/AWAY_WIN/NONE)", example = "HOME_WIN")
    private String bestChoice;

    @Schema(description = "最优期望选项名称", example = "主胜")
    private String bestChoiceName;

    @Schema(description = "最高期望ROI(%)", example = "-0.35")
    private BigDecimal maxRoi;

    @Schema(description = "量化策略与复盘建议", example = "历史样本主胜率达64.3%，主胜期望ROI为-0.35%，庄家抽水率低，属较稳妥选项；穿盘率42.9%，需警惕赢球输盘。")
    private String advice;

    @Schema(description = "风险等级 (LOW:样本充足高置信度, MEDIUM:中等参考, HIGH:样本过少谨慎参考)", example = "LOW")
    private String riskLevel;

    // ==================== 辅助进阶统计 ====================

    @Schema(description = "总进球数分布统计 Top3 (如 {'2球': 5, '3球': 4})")
    private Map<String, Long> goalsDistribution;

    @Schema(description = "半全场分布统计 Top3 (如 {'胜胜': 6, '平胜': 3})")
    private Map<String, Long> halfFullDistribution;

    @Schema(description = "匹配到的历史样本比赛明细列表")
    private List<MatchedSampleItemVO> sampleMatches;

    @Schema(description = "全维度玩法综合ROI天梯排名列表 (按ROI从高到低排列)")
    private List<RoiItemVO> allRoiRankings;

    @Schema(description = "总进球数玩法选项ROI列表")
    private List<RoiItemVO> goalsRoiList;

    @Schema(description = "半全场玩法选项ROI列表")
    private List<RoiItemVO> halfFullRoiList;

    @Schema(description = "输入的让球主胜 (让胜) 赔率", example = "2.45")
    private BigDecimal inputHandicapHomeWinOdds;

    @Schema(description = "输入的让球平局 (让平) 赔率", example = "3.50")
    private BigDecimal inputHandicapDrawOdds;

    @Schema(description = "输入的让球客胜 (让负) 赔率", example = "2.30")
    private BigDecimal inputHandicapAwayWinOdds;

    @Schema(description = "让胜打出概率(%)", example = "42.86")
    private BigDecimal handicapWinProb;

    @Schema(description = "让平打出概率(%)", example = "28.57")
    private BigDecimal handicapDrawProb;

    @Schema(description = "让负打出概率(%)", example = "28.57")
    private BigDecimal handicapLossProb;

    @Schema(description = "让胜场次", example = "6")
    private Integer handicapWinCount;

    @Schema(description = "让平场次", example = "4")
    private Integer handicapDrawCount;

    @Schema(description = "让负场次", example = "4")
    private Integer handicapLossCount;

    @Schema(description = "让胜期望ROI(%)", example = "5.01")
    private BigDecimal handicapWinRoi;

    @Schema(description = "让平期望ROI(%)", example = "-0.01")
    private BigDecimal handicapDrawRoi;

    @Schema(description = "让负期望ROI(%)", example = "-34.29")
    private BigDecimal handicapLossRoi;

    @Schema(description = "让球胜平负玩法选项ROI列表")
    private List<RoiItemVO> handicapRoiList;

    @Schema(description = "准确比分玩法选项ROI列表")
    private List<RoiItemVO> scoreRoiList;

    @Schema(description = "输入的0球赔率 (若提供，将开启双维度关联)", example = "9.50")
    private BigDecimal inputZeroGoalsOdds;

    @Schema(description = "总进球数打出概率与期望ROI全景列表 (0~7+球)")
    private List<GoalProbItemVO> goalsProbList;

    @Schema(description = "0球赔率与让球方赔率双维度关联分析")
    private TwoDimensionAnalysisVO twoDimensionAnalysis;

    @Schema(description = "总进球数打出概率与期望ROI明细项")
    public static class GoalProbItemVO {
        private String goals;
        private String goalsName;
        private Integer hitCount;
        private Integer sampleCount;
        private BigDecimal probability;
        private BigDecimal odds;
        private BigDecimal roi;
        private Boolean isValue;

        public GoalProbItemVO() {}

        public GoalProbItemVO(String goals, String goalsName, Integer hitCount, Integer sampleCount,
                              BigDecimal probability, BigDecimal odds, BigDecimal roi, Boolean isValue) {
            this.goals = goals;
            this.goalsName = goalsName;
            this.hitCount = hitCount;
            this.sampleCount = sampleCount;
            this.probability = probability;
            this.odds = odds;
            this.roi = roi;
            this.isValue = isValue;
        }

        public String getGoals() { return goals; }
        public void setGoals(String goals) { this.goals = goals; }

        public String getGoalsName() { return goalsName; }
        public void setGoalsName(String goalsName) { this.goalsName = goalsName; }

        public Integer getHitCount() { return hitCount; }
        public void setHitCount(Integer hitCount) { this.hitCount = hitCount; }

        public Integer getSampleCount() { return sampleCount; }
        public void setSampleCount(Integer sampleCount) { this.sampleCount = sampleCount; }

        public BigDecimal getProbability() { return probability; }
        public void setProbability(BigDecimal probability) { this.probability = probability; }

        public BigDecimal getOdds() { return odds; }
        public void setOdds(BigDecimal odds) { this.odds = odds; }

        public BigDecimal getRoi() { return roi; }
        public void setRoi(BigDecimal roi) { this.roi = roi; }

        public Boolean getIsValue() { return isValue; }
        public void setIsValue(Boolean isValue) { this.isValue = isValue; }
    }

    @Schema(description = "0球赔率与让球方赔率双维度关联分析VO")
    public static class TwoDimensionAnalysisVO {
        private BigDecimal inputHandicapOdds;
        private BigDecimal inputZeroGoalsOdds;
        private Integer dualSampleCount;
        private String dualOddsRangeDesc;
        private BigDecimal dualAvgGoals;
        private Map<String, BigDecimal> dualGoalsProbMap;
        private String dualTopGoals;
        private String correlationInsight;
        private List<MatrixCellVO> correlationMatrix;

        public TwoDimensionAnalysisVO() {}

        public BigDecimal getInputHandicapOdds() { return inputHandicapOdds; }
        public void setInputHandicapOdds(BigDecimal inputHandicapOdds) { this.inputHandicapOdds = inputHandicapOdds; }

        public BigDecimal getInputZeroGoalsOdds() { return inputZeroGoalsOdds; }
        public void setInputZeroGoalsOdds(BigDecimal inputZeroGoalsOdds) { this.inputZeroGoalsOdds = inputZeroGoalsOdds; }

        public Integer getDualSampleCount() { return dualSampleCount; }
        public void setDualSampleCount(Integer dualSampleCount) { this.dualSampleCount = dualSampleCount; }

        public String getDualOddsRangeDesc() { return dualOddsRangeDesc; }
        public void setDualOddsRangeDesc(String dualOddsRangeDesc) { this.dualOddsRangeDesc = dualOddsRangeDesc; }

        public BigDecimal getDualAvgGoals() { return dualAvgGoals; }
        public void setDualAvgGoals(BigDecimal dualAvgGoals) { this.dualAvgGoals = dualAvgGoals; }

        public Map<String, BigDecimal> getDualGoalsProbMap() { return dualGoalsProbMap; }
        public void setDualGoalsProbMap(Map<String, BigDecimal> dualGoalsProbMap) { this.dualGoalsProbMap = dualGoalsProbMap; }

        public String getDualTopGoals() { return dualTopGoals; }
        public void setDualTopGoals(String dualTopGoals) { this.dualTopGoals = dualTopGoals; }

        public String getCorrelationInsight() { return correlationInsight; }
        public void setCorrelationInsight(String correlationInsight) { this.correlationInsight = correlationInsight; }

        public List<MatrixCellVO> getCorrelationMatrix() { return correlationMatrix; }
        public void setCorrelationMatrix(List<MatrixCellVO> correlationMatrix) { this.correlationMatrix = correlationMatrix; }
    }

    @Schema(description = "双维度关联矩阵单元格VO")
    public static class MatrixCellVO {
        private String handicapOddsRange;
        private String zeroOddsRange;
        private Integer count;
        private BigDecimal avgGoals;
        private String topGoals;

        public MatrixCellVO() {}

        public MatrixCellVO(String handicapOddsRange, String zeroOddsRange, Integer count, BigDecimal avgGoals, String topGoals) {
            this.handicapOddsRange = handicapOddsRange;
            this.zeroOddsRange = zeroOddsRange;
            this.count = count;
            this.avgGoals = avgGoals;
            this.topGoals = topGoals;
        }

        public String getHandicapOddsRange() { return handicapOddsRange; }
        public void setHandicapOddsRange(String handicapOddsRange) { this.handicapOddsRange = handicapOddsRange; }

        public String getZeroOddsRange() { return zeroOddsRange; }
        public void setZeroOddsRange(String zeroOddsRange) { this.zeroOddsRange = zeroOddsRange; }

        public Integer getCount() { return count; }
        public void setCount(Integer count) { this.count = count; }

        public BigDecimal getAvgGoals() { return avgGoals; }
        public void setAvgGoals(BigDecimal avgGoals) { this.avgGoals = avgGoals; }

        public String getTopGoals() { return topGoals; }
        public void setTopGoals(String topGoals) { this.topGoals = topGoals; }
    }

    public static class RoiItemVO {
        private String category;
        private String categoryName;
        private String optionKey;
        private String optionName;
        private BigDecimal odds;
        private Integer hitCount;
        private Integer sampleCount;
        private BigDecimal probability;
        private BigDecimal roi;
        private Boolean isValue;

        public RoiItemVO() {}

        public RoiItemVO(String category, String categoryName, String optionKey, String optionName,
                         BigDecimal odds, Integer hitCount, Integer sampleCount,
                         BigDecimal probability, BigDecimal roi, Boolean isValue) {
            this.category = category;
            this.categoryName = categoryName;
            this.optionKey = optionKey;
            this.optionName = optionName;
            this.odds = odds;
            this.hitCount = hitCount;
            this.sampleCount = sampleCount;
            this.probability = probability;
            this.roi = roi;
            this.isValue = isValue;
        }

        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }

        public String getCategoryName() { return categoryName; }
        public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

        public String getOptionKey() { return optionKey; }
        public void setOptionKey(String optionKey) { this.optionKey = optionKey; }

        public String getOptionName() { return optionName; }
        public void setOptionName(String optionName) { this.optionName = optionName; }

        public BigDecimal getOdds() { return odds; }
        public void setOdds(BigDecimal odds) { this.odds = odds; }

        public Integer getHitCount() { return hitCount; }
        public void setHitCount(Integer hitCount) { this.hitCount = hitCount; }

        public Integer getSampleCount() { return sampleCount; }
        public void setSampleCount(Integer sampleCount) { this.sampleCount = sampleCount; }

        public BigDecimal getProbability() { return probability; }
        public void setProbability(BigDecimal probability) { this.probability = probability; }

        public BigDecimal getRoi() { return roi; }
        public void setRoi(BigDecimal roi) { this.roi = roi; }

        public Boolean getIsValue() { return isValue; }
        public void setIsValue(Boolean isValue) { this.isValue = isValue; }
    }

    public static class MatchedSampleItemVO {
        private Long id;
        private String matchDate;
        private String leagueName;
        private String homeTeam;
        private String awayTeam;
        private String fullScore;
        private String halfScore;
        private String matchResult;
        private String matchResultName;
        private BigDecimal resultOdds;
        private BigDecimal handicapOdds;
        private BigDecimal homeWinOdds;
        private BigDecimal drawOdds;
        private BigDecimal awayWinOdds;
        private Boolean isBreak;
        private String halfFullResult;
        private Integer totalGoals;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getMatchDate() {
            return matchDate;
        }

        public void setMatchDate(String matchDate) {
            this.matchDate = matchDate;
        }

        public String getLeagueName() {
            return leagueName;
        }

        public void setLeagueName(String leagueName) {
            this.leagueName = leagueName;
        }

        public String getHomeTeam() {
            return homeTeam;
        }

        public void setHomeTeam(String homeTeam) {
            this.homeTeam = homeTeam;
        }

        public String getAwayTeam() {
            return awayTeam;
        }

        public void setAwayTeam(String awayTeam) {
            this.awayTeam = awayTeam;
        }

        public String getFullScore() {
            return fullScore;
        }

        public void setFullScore(String fullScore) {
            this.fullScore = fullScore;
        }

        public String getHalfScore() {
            return halfScore;
        }

        public void setHalfScore(String halfScore) {
            this.halfScore = halfScore;
        }

        public String getMatchResult() {
            return matchResult;
        }

        public void setMatchResult(String matchResult) {
            this.matchResult = matchResult;
        }

        public String getMatchResultName() {
            return matchResultName;
        }

        public void setMatchResultName(String matchResultName) {
            this.matchResultName = matchResultName;
        }

        public BigDecimal getResultOdds() {
            return resultOdds;
        }

        public void setResultOdds(BigDecimal resultOdds) {
            this.resultOdds = resultOdds;
        }

        public BigDecimal getHandicapOdds() {
            return handicapOdds;
        }

        public void setHandicapOdds(BigDecimal handicapOdds) {
            this.handicapOdds = handicapOdds;
        }

        public BigDecimal getHomeWinOdds() {
            return homeWinOdds;
        }

        public void setHomeWinOdds(BigDecimal homeWinOdds) {
            this.homeWinOdds = homeWinOdds;
        }

        public BigDecimal getDrawOdds() {
            return drawOdds;
        }

        public void setDrawOdds(BigDecimal drawOdds) {
            this.drawOdds = drawOdds;
        }

        public BigDecimal getAwayWinOdds() {
            return awayWinOdds;
        }

        public void setAwayWinOdds(BigDecimal awayWinOdds) {
            this.awayWinOdds = awayWinOdds;
        }

        public Boolean getIsBreak() {
            return isBreak;
        }

        public void setIsBreak(Boolean isBreak) {
            this.isBreak = isBreak;
        }

        public String getHalfFullResult() {
            return halfFullResult;
        }

        public void setHalfFullResult(String halfFullResult) {
            this.halfFullResult = halfFullResult;
        }

        public Integer getTotalGoals() {
            return totalGoals;
        }

        public void setTotalGoals(Integer totalGoals) {
            this.totalGoals = totalGoals;
        }
    }

    // ==================== Getters & Setters ====================

    public Integer getSampleCount() {
        return sampleCount;
    }

    public void setSampleCount(Integer sampleCount) {
        this.sampleCount = sampleCount;
    }

    public String getOddsRangeDesc() {
        return oddsRangeDesc;
    }

    public void setOddsRangeDesc(String oddsRangeDesc) {
        this.oddsRangeDesc = oddsRangeDesc;
    }

    public BigDecimal getMinOdds() {
        return minOdds;
    }

    public void setMinOdds(BigDecimal minOdds) {
        this.minOdds = minOdds;
    }

    public BigDecimal getMaxOdds() {
        return maxOdds;
    }

    public void setMaxOdds(BigDecimal maxOdds) {
        this.maxOdds = maxOdds;
    }

    public String getMatchSystem() {
        return matchSystem;
    }

    public void setMatchSystem(String matchSystem) {
        this.matchSystem = matchSystem;
    }

    public String getMatchSystemDesc() {
        return matchSystemDesc;
    }

    public void setMatchSystemDesc(String matchSystemDesc) {
        this.matchSystemDesc = matchSystemDesc;
    }

    public String getHandicapSide() {
        return handicapSide;
    }

    public void setHandicapSide(String handicapSide) {
        this.handicapSide = handicapSide;
    }

    public String getHandicapSideDesc() {
        return handicapSideDesc;
    }

    public void setHandicapSideDesc(String handicapSideDesc) {
        this.handicapSideDesc = handicapSideDesc;
    }

    public BigDecimal getTargetOdds() {
        return targetOdds;
    }

    public void setTargetOdds(BigDecimal targetOdds) {
        this.targetOdds = targetOdds;
    }

    public BigDecimal getTolerance() {
        return tolerance;
    }

    public void setTolerance(BigDecimal tolerance) {
        this.tolerance = tolerance;
    }

    public Integer getSampleLimit() {
        return sampleLimit;
    }

    public void setSampleLimit(Integer sampleLimit) {
        this.sampleLimit = sampleLimit;
    }

    public Boolean getPreciseMatch() {
        return preciseMatch;
    }

    public void setPreciseMatch(Boolean preciseMatch) {
        this.preciseMatch = preciseMatch;
    }

    public BigDecimal getInputHomeWinOdds() {
        return inputHomeWinOdds;
    }

    public void setInputHomeWinOdds(BigDecimal inputHomeWinOdds) {
        this.inputHomeWinOdds = inputHomeWinOdds;
    }

    public BigDecimal getInputDrawOdds() {
        return inputDrawOdds;
    }

    public void setInputDrawOdds(BigDecimal inputDrawOdds) {
        this.inputDrawOdds = inputDrawOdds;
    }

    public BigDecimal getInputAwayWinOdds() {
        return inputAwayWinOdds;
    }

    public void setInputAwayWinOdds(BigDecimal inputAwayWinOdds) {
        this.inputAwayWinOdds = inputAwayWinOdds;
    }

    public BigDecimal getHomeWinProb() {
        return homeWinProb;
    }

    public void setHomeWinProb(BigDecimal homeWinProb) {
        this.homeWinProb = homeWinProb;
    }

    public BigDecimal getDrawProb() {
        return drawProb;
    }

    public void setDrawProb(BigDecimal drawProb) {
        this.drawProb = drawProb;
    }

    public BigDecimal getAwayWinProb() {
        return awayWinProb;
    }

    public void setAwayWinProb(BigDecimal awayWinProb) {
        this.awayWinProb = awayWinProb;
    }

    public BigDecimal getBreakProb() {
        return breakProb;
    }

    public void setBreakProb(BigDecimal breakProb) {
        this.breakProb = breakProb;
    }

    public Integer getHomeWinCount() {
        return homeWinCount;
    }

    public void setHomeWinCount(Integer homeWinCount) {
        this.homeWinCount = homeWinCount;
    }

    public Integer getDrawCount() {
        return drawCount;
    }

    public void setDrawCount(Integer drawCount) {
        this.drawCount = drawCount;
    }

    public Integer getAwayWinCount() {
        return awayWinCount;
    }

    public void setAwayWinCount(Integer awayWinCount) {
        this.awayWinCount = awayWinCount;
    }

    public Integer getBreakCount() {
        return breakCount;
    }

    public void setBreakCount(Integer breakCount) {
        this.breakCount = breakCount;
    }

    public BigDecimal getHomeWinRoi() {
        return homeWinRoi;
    }

    public void setHomeWinRoi(BigDecimal homeWinRoi) {
        this.homeWinRoi = homeWinRoi;
    }

    public BigDecimal getDrawRoi() {
        return drawRoi;
    }

    public void setDrawRoi(BigDecimal drawRoi) {
        this.drawRoi = drawRoi;
    }

    public BigDecimal getAwayWinRoi() {
        return awayWinRoi;
    }

    public void setAwayWinRoi(BigDecimal awayWinRoi) {
        this.awayWinRoi = awayWinRoi;
    }

    public String getBestChoice() {
        return bestChoice;
    }

    public void setBestChoice(String bestChoice) {
        this.bestChoice = bestChoice;
    }

    public String getBestChoiceName() {
        return bestChoiceName;
    }

    public void setBestChoiceName(String bestChoiceName) {
        this.bestChoiceName = bestChoiceName;
    }

    public BigDecimal getMaxRoi() {
        return maxRoi;
    }

    public void setMaxRoi(BigDecimal maxRoi) {
        this.maxRoi = maxRoi;
    }

    public String getAdvice() {
        return advice;
    }

    public void setAdvice(String advice) {
        this.advice = advice;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public Map<String, Long> getGoalsDistribution() {
        return goalsDistribution;
    }

    public void setGoalsDistribution(Map<String, Long> goalsDistribution) {
        this.goalsDistribution = goalsDistribution;
    }

    public Map<String, Long> getHalfFullDistribution() {
        return halfFullDistribution;
    }

    public void setHalfFullDistribution(Map<String, Long> halfFullDistribution) {
        this.halfFullDistribution = halfFullDistribution;
    }

    public List<MatchedSampleItemVO> getSampleMatches() {
        return sampleMatches;
    }

    public void setSampleMatches(List<MatchedSampleItemVO> sampleMatches) {
        this.sampleMatches = sampleMatches;
    }

    public List<RoiItemVO> getAllRoiRankings() {
        return allRoiRankings;
    }

    public void setAllRoiRankings(List<RoiItemVO> allRoiRankings) {
        this.allRoiRankings = allRoiRankings;
    }

    public List<RoiItemVO> getGoalsRoiList() {
        return goalsRoiList;
    }

    public void setGoalsRoiList(List<RoiItemVO> goalsRoiList) {
        this.goalsRoiList = goalsRoiList;
    }

    public List<RoiItemVO> getHalfFullRoiList() {
        return halfFullRoiList;
    }

    public void setHalfFullRoiList(List<RoiItemVO> halfFullRoiList) {
        this.halfFullRoiList = halfFullRoiList;
    }

    public List<RoiItemVO> getScoreRoiList() {
        return scoreRoiList;
    }

    public void setScoreRoiList(List<RoiItemVO> scoreRoiList) {
        this.scoreRoiList = scoreRoiList;
    }

    public BigDecimal getInputHandicapHomeWinOdds() {
        return inputHandicapHomeWinOdds;
    }

    public void setInputHandicapHomeWinOdds(BigDecimal inputHandicapHomeWinOdds) {
        this.inputHandicapHomeWinOdds = inputHandicapHomeWinOdds;
    }

    public BigDecimal getInputHandicapDrawOdds() {
        return inputHandicapDrawOdds;
    }

    public void setInputHandicapDrawOdds(BigDecimal inputHandicapDrawOdds) {
        this.inputHandicapDrawOdds = inputHandicapDrawOdds;
    }

    public BigDecimal getInputHandicapAwayWinOdds() {
        return inputHandicapAwayWinOdds;
    }

    public void setInputHandicapAwayWinOdds(BigDecimal inputHandicapAwayWinOdds) {
        this.inputHandicapAwayWinOdds = inputHandicapAwayWinOdds;
    }

    public BigDecimal getHandicapWinProb() {
        return handicapWinProb;
    }

    public void setHandicapWinProb(BigDecimal handicapWinProb) {
        this.handicapWinProb = handicapWinProb;
    }

    public BigDecimal getHandicapDrawProb() {
        return handicapDrawProb;
    }

    public void setHandicapDrawProb(BigDecimal handicapDrawProb) {
        this.handicapDrawProb = handicapDrawProb;
    }

    public BigDecimal getHandicapLossProb() {
        return handicapLossProb;
    }

    public void setHandicapLossProb(BigDecimal handicapLossProb) {
        this.handicapLossProb = handicapLossProb;
    }

    public Integer getHandicapWinCount() {
        return handicapWinCount;
    }

    public void setHandicapWinCount(Integer handicapWinCount) {
        this.handicapWinCount = handicapWinCount;
    }

    public Integer getHandicapDrawCount() {
        return handicapDrawCount;
    }

    public void setHandicapDrawCount(Integer handicapDrawCount) {
        this.handicapDrawCount = handicapDrawCount;
    }

    public Integer getHandicapLossCount() {
        return handicapLossCount;
    }

    public void setHandicapLossCount(Integer handicapLossCount) {
        this.handicapLossCount = handicapLossCount;
    }

    public BigDecimal getHandicapWinRoi() {
        return handicapWinRoi;
    }

    public void setHandicapWinRoi(BigDecimal handicapWinRoi) {
        this.handicapWinRoi = handicapWinRoi;
    }

    public BigDecimal getHandicapDrawRoi() {
        return handicapDrawRoi;
    }

    public void setHandicapDrawRoi(BigDecimal handicapDrawRoi) {
        this.handicapDrawRoi = handicapDrawRoi;
    }

    public BigDecimal getHandicapLossRoi() {
        return handicapLossRoi;
    }

    public void setHandicapLossRoi(BigDecimal handicapLossRoi) {
        this.handicapLossRoi = handicapLossRoi;
    }

    public List<RoiItemVO> getHandicapRoiList() {
        return handicapRoiList;
    }

    public void setHandicapRoiList(List<RoiItemVO> handicapRoiList) {
        this.handicapRoiList = handicapRoiList;
    }

    public BigDecimal getInputZeroGoalsOdds() {
        return inputZeroGoalsOdds;
    }

    public void setInputZeroGoalsOdds(BigDecimal inputZeroGoalsOdds) {
        this.inputZeroGoalsOdds = inputZeroGoalsOdds;
    }

    public List<GoalProbItemVO> getGoalsProbList() {
        return goalsProbList;
    }

    public void setGoalsProbList(List<GoalProbItemVO> goalsProbList) {
        this.goalsProbList = goalsProbList;
    }

    public TwoDimensionAnalysisVO getTwoDimensionAnalysis() {
        return twoDimensionAnalysis;
    }

    public void setTwoDimensionAnalysis(TwoDimensionAnalysisVO twoDimensionAnalysis) {
        this.twoDimensionAnalysis = twoDimensionAnalysis;
    }
}

