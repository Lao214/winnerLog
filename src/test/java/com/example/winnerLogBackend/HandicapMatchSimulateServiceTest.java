package com.example.winnerLogBackend;

import com.example.winnerLogBackend.dto.request.HandicapMatchSimulateRequest;
import com.example.winnerLogBackend.dto.response.HandicapMatchSimulationVO;
import com.example.winnerLogBackend.entity.HandicapMatchRecord;
import com.example.winnerLogBackend.repository.HandicapMatchRecordRepository;
import com.example.winnerLogBackend.service.HandicapMatchRecordService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.BEFORE_EACH_TEST_METHOD)
public class HandicapMatchSimulateServiceTest {

    @Autowired
    private HandicapMatchRecordService service;

    @Autowired
    private HandicapMatchRecordRepository repository;

    @BeforeEach
    void setup() {
        repository.deleteAll();
    }

    private HandicapMatchRecord buildRecord(
            LocalDate date,
            String homeTeam,
            BigDecimal homeOdds,
            BigDecimal drawOdds,
            BigDecimal awayOdds,
            String fullScore
    ) {
        HandicapMatchRecord r = new HandicapMatchRecord();
        r.setMatchDate(date);
        r.setLeagueName("英超");
        r.setMatchSystem("LEAGUE");
        r.setHomeTeam(homeTeam);
        r.setAwayTeam("客队");
        r.setHandicapSide("HOME");
        r.setHandicapValue(new BigDecimal("-1.00"));
        r.setHomeWinOdds(homeOdds);
        r.setDrawOdds(drawOdds);
        r.setAwayWinOdds(awayOdds);
        r.setHandicapOdds(homeOdds);
        r.setFullScore(fullScore);
        r.autoCalculateDerivedFields();
        return r;
    }

    @Test
    @DisplayName("测试样本步幅容差0.02与更精样本查找(三赔共筛)")
    void testTolerance002AndPreciseMatch() {
        repository.saveAll(List.of(
                // 完全吻合 1.55 / 3.80 / 5.20
                buildRecord(LocalDate.of(2026, 12, 10), "MatchA", new BigDecimal("1.55"), new BigDecimal("3.80"), new BigDecimal("5.20"), "2:0"),
                // 主赔差 0.02，平/客差 0.01 -> 在 ±0.02 三赔精查中应命中
                buildRecord(LocalDate.of(2026, 12, 9), "MatchB", new BigDecimal("1.57"), new BigDecimal("3.81"), new BigDecimal("5.19"), "1:0"),
                // 主赔相同 1.55，但平/客完全不同套路 -> 仅普通查找命中，三赔精查不命中
                buildRecord(LocalDate.of(2026, 12, 8), "MatchC", new BigDecimal("1.55"), new BigDecimal("3.20"), new BigDecimal("4.10"), "1:1"),
                // 主赔差 0.04 -> 0.02 容差不命中，0.05 容差命中
                buildRecord(LocalDate.of(2026, 12, 7), "MatchD", new BigDecimal("1.59"), new BigDecimal("3.80"), new BigDecimal("5.20"), "3:0")
        ));

        HandicapMatchSimulateRequest req = new HandicapMatchSimulateRequest();
        req.setMatchSystem("LEAGUE");
        req.setHandicapSide("HOME");
        req.setHomeWinOdds(new BigDecimal("1.55"));
        req.setDrawOdds(new BigDecimal("3.80"));
        req.setAwayWinOdds(new BigDecimal("5.20"));
        req.setTolerance(new BigDecimal("0.02"));
        req.setPreciseMatch(false);

        HandicapMatchSimulationVO normal002 = service.simulateMatch(req);
        assertEquals(3, normal002.getSampleCount(), "0.02容差普通查找应命中MatchA, MatchB, MatchC");

        req.setPreciseMatch(true);
        HandicapMatchSimulationVO precise002 = service.simulateMatch(req);
        assertEquals(2, precise002.getSampleCount(), "0.02容差三赔精查应只命中MatchA, MatchB");
        assertTrue(precise002.getOddsRangeDesc().contains("三赔精查"));
        assertNotNull(precise002.getSampleMatches().get(0).getDrawOdds());
    }

    @Test
    @DisplayName("测试样本数量限制(近100场/近200场/全部)按距今时间截取")
    void testSampleLimitRecentMatches() {
        List<HandicapMatchRecord> batch = new ArrayList<>();
        // 构造 210 场历史数据：
        // 总计210场 (i=0..209, 209最新):
        // 最早 10 场 (i=0..9): 超出近200场，赔率匹配 1.55/3.80/5.20 (10场)
        // 中间第 50..59 场 (属于近101~200场内，即 i=10..109): 赔率匹配 1.55/3.80/5.20 (10场)
        // 最近 100 场 (i=110..209): 最后 5 场 (i=205..209) 匹配 1.55/3.80/5.20 (5场)
        // 合计：近100场命中5场；近200场命中15场；全部210场命中25场
        LocalDate baseDate = LocalDate.of(2026, 1, 1);
        for (int i = 0; i < 210; i++) {
            boolean matchesOdds = (i < 10) || (i >= 50 && i < 60) || (i >= 205);
            BigDecimal hOdds = matchesOdds ? new BigDecimal("1.55") : new BigDecimal("2.20");
            batch.add(buildRecord(baseDate.plusDays(i), "Team" + i, hOdds, new BigDecimal("3.80"), new BigDecimal("5.20"), "2:0"));
        }
        repository.saveAll(batch);

        HandicapMatchSimulateRequest req = new HandicapMatchSimulateRequest();
        req.setMatchSystem("LEAGUE");
        req.setHandicapSide("HOME");
        req.setHomeWinOdds(new BigDecimal("1.55"));
        req.setDrawOdds(new BigDecimal("3.80"));
        req.setAwayWinOdds(new BigDecimal("5.20"));
        req.setTolerance(new BigDecimal("0.05"));
        req.setPreciseMatch(true);

        req.setSampleLimit(100);
        HandicapMatchSimulationVO recent100 = service.simulateMatch(req);
        assertEquals(5, recent100.getSampleCount(), "近100场样本池内应只命中5场");

        req.setSampleLimit(200);
        HandicapMatchSimulationVO recent200 = service.simulateMatch(req);
        assertEquals(15, recent200.getSampleCount(), "近200场样本池内应命中15场");

        req.setSampleLimit(null);
        HandicapMatchSimulationVO all = service.simulateMatch(req);
        assertEquals(25, all.getSampleCount(), "全部样本应命中25场");
    }
}
