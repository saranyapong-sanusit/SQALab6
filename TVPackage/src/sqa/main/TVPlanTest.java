package sqa.main;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TVPlanTest {

    @ParameterizedTest(name = "TC{index}: {0}, offline={1}, live={2}, discount={3} => expected={4}")
    @CsvSource({
        // Standard cases
        "STANDARD, false, false, false, 150",
        "STANDARD, true, false, false, 250",
        "STANDARD, false, true, false, 250",
        "STANDARD, true, true, false, 350",
        "STANDARD, false, false, true, 100",
        "STANDARD, true, false, true, 200",
        "STANDARD, false, true, true, 200",
        "STANDARD, true, true, true, 300",
        // Premium cases
        "PREMIUM, false, false, false, 350",
        "PREMIUM, true, false, false, 450",
        "PREMIUM, false, true, false, 450",
        "PREMIUM, true, true, false, 550",
        "PREMIUM, false, false, true, 300",
        "PREMIUM, true, false, true, 400",
        "PREMIUM, false, true, true, 400",
        "PREMIUM, true, true, true, 500",
        // Family cases
        "FAMILY, false, false, false, 450",
        "FAMILY, true, false, false, 550",
        "FAMILY, false, true, false, 550",
        "FAMILY, true, true, false, 650",
        "FAMILY, false, false, true, 400",
        "FAMILY, true, false, true, 500",
        "FAMILY, false, true, true, 500",
        "FAMILY, true, true, true, 600"
    })
    void testPricePerMonth(
            TVPlan.TVPackage pkg,
            boolean offlineWatching,
            boolean liveService,
            boolean oneYearDiscount,
            double expectedFee
    ) {
        TVPlan plan = new TVPlan(offlineWatching, liveService, oneYearDiscount);
        double actual = plan.pricePerMonth(pkg);
        assertEquals(expectedFee, actual, 0.001);
    }
}
