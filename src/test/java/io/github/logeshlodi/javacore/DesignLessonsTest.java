package io.github.logeshlodi.javacore;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.logeshlodi.javacore.lesson30_solid.DependencyInversionExample;
import io.github.logeshlodi.javacore.lesson30_solid.InterfaceSegregationExample;
import io.github.logeshlodi.javacore.lesson30_solid.LiskovSubstitutionExample;
import io.github.logeshlodi.javacore.lesson30_solid.OpenClosedExample;
import io.github.logeshlodi.javacore.lesson30_solid.SingleResponsibilityExample;
import io.github.logeshlodi.javacore.lesson31_designpatterns.AdapterPatternExample;
import io.github.logeshlodi.javacore.lesson31_designpatterns.BuilderPatternExample;
import io.github.logeshlodi.javacore.lesson31_designpatterns.DecoratorPatternExample;
import io.github.logeshlodi.javacore.lesson31_designpatterns.FactoryPatternExample;
import io.github.logeshlodi.javacore.lesson31_designpatterns.ObserverPatternExample;
import io.github.logeshlodi.javacore.lesson31_designpatterns.StrategyPatternExample;
import io.github.logeshlodi.javacore.lesson31_designpatterns.TemplateMethodExample;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.LruCacheExample;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.ParkingLotExample;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.RateLimiterExample;
import io.github.logeshlodi.javacore.lesson32_lowleveldesign.VendingMachineExample;
import io.github.logeshlodi.javacore.support.LessonRunner;
import org.junit.jupiter.api.Test;

/** Checks what lessons 30 to 32 print: each program shows the point of its principle, pattern or design. */
class DesignLessonsTest {

    @Test
    void singleResponsibilityGivesTheSameAnswerFromSmallClasses() {
        assertThat(LessonRunner.run(SingleResponsibilityExample.class).lines())
                .containsExactly("[god] 2/3 passed", "[split] 2 passed, 1 failed");
    }

    @Test
    void openClosedAddsDiscountsWithoutChangingCheckout() {
        assertThat(LessonRunner.run(OpenClosedExample.class).lines())
                .containsExactly("normal day: 6000.0", "festival: 5150.0", "first order: 5900.0");
    }

    @Test
    void liskovShowsTheSquareBreakingTheRectanglePromise() {
        assertThat(LessonRunner.run(LiskovSubstitutionExample.class))
                .contains("Rectangle keeps the promise: true", "Square keeps the promise: false",
                        "Box[width=5, height=4] area 20", "EqualBox[side=4] area 16");
    }

    @Test
    void smallInterfacesOfferOnlyWhatAnElementCanDo() {
        assertThat(LessonRunner.run(InterfaceSegregationExample.class))
                .contains("fat interface fails at run time: a label cannot be typed into",
                        "typed 'laptop' into Search", "clicked Go", "label reads: Total: 450");
    }

    @Test
    void injectedNotifierCanBeAFake() {
        assertThat(LessonRunner.run(DependencyInversionExample.class).lines())
                .containsExactly("[console] Nightly run has 2 failures", "the fake recorded: [Nightly run is green]");
    }

    @Test
    void factoryCreatesByNameAndRefusesUnknownNames() {
        assertThat(LessonRunner.run(FactoryPatternExample.class).lines()).containsExactly(
                "Chrome (headless) opened https://example.test",
                "Firefox opened https://example.test",
                "Unknown browser 'opera'. Use chrome or firefox.");
    }

    @Test
    void builderFillsDefaultsAndChecksTheResult() {
        assertThat(LessonRunner.run(BuilderPatternExample.class).lines()).containsExactly(
                "Customer[name=Test Customer, email=customer@example.test, country=IN, premium=false, age=30]",
                "Customer[name=Asha, email=customer@example.test, country=SG, premium=true, age=30]",
                "refused: A customer must be an adult, got age 16");
    }

    @Test
    void strategyIsChosenByName() {
        assertThat(LessonRunner.run(StrategyPatternExample.class))
                .contains("ui: typed asha's name and password into the login page",
                        "api: POST /api/login for asha, stored the token in a cookie",
                        "mock: used the fixed mock token for asha");
    }

    @Test
    void observersReactToTheSameEvent() {
        assertThat(LessonRunner.run(ObserverPatternExample.class).lines())
                .containsExactly("screenshot saved for checkout", "report: [login: PASS, checkout: FAIL]");
    }

    @Test
    void decoratorsAddRetriesAndLogging() {
        assertThat(LessonRunner.run(DecoratorPatternExample.class).lines())
                .containsExactly("200 OK /orders/42", "calls logged: 3");
    }

    @Test
    void templateAlwaysTearsDown() {
        assertThat(LessonRunner.run(TemplateMethodExample.class).lines()).containsExactly(
                "SearchTest passed=true [start browser, search for 'java', quit browser]",
                "BrokenCartTest passed=false [start browser, open cart, failed: cart is empty, quit browser]");
    }

    @Test
    void adapterLetsTheDashboardReadTheOldSuite() {
        assertThat(LessonRunner.run(AdapterPatternExample.class)).contains(
                "1 of 2 passed [Result[test=TC001_Login, passed=true], Result[test=TC002_Search, passed=false]]");
    }

    @Test
    void lowLevelDesignProgramsPrintTheirScenario() {
        assertThat(LessonRunner.run(ParkingLotExample.class).lines()).containsExactly(
                "bike parked in B1, third car in T1", "a truck now: -1", "car fee for 2h10m: 90", "free spots: 1");
        assertThat(LessonRunner.run(VendingMachineExample.class).lines()).containsExactly(
                "insert money first", "balance 20", "need 10 more", "balance 40",
                "here is your coffee, change 10", "balance 50", "coffee is sold out", "refunded 50");
        assertThat(LessonRunner.run(LruCacheExample.class)).contains("cached users: [asha, meena]");
        assertThat(LessonRunner.run(RateLimiterExample.class))
                .contains("burst of 4, then one after a second: 200 200 200 429 200");
    }
}
