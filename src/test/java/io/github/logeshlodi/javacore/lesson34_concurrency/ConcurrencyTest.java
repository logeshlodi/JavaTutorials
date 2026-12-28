package io.github.logeshlodi.javacore.lesson34_concurrency;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.IntStream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/** Every test has a time limit: a concurrency bug usually shows up as a test that never ends. */
@DisplayName("Lesson 34: java.util.concurrent")
@Timeout(value = 20, unit = TimeUnit.SECONDS, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
class ConcurrencyTest {

    @Test
    void aBusyLockIsGivenUpAfterTheTimeLimit() throws InterruptedException {
        LockExample.Account account = new LockExample.Account(100);
        account.lock().lock();
        try {
            boolean worked = CompletableFuture.supplyAsync(() -> {
                try {
                    return account.deposit(50, 20);
                } catch (InterruptedException e) {
                    throw new IllegalStateException(e);
                }
            }).join();
            assertThat(worked).isFalse();
        } finally {
            account.lock().unlock();
        }
        assertThat(account.deposit(50, 20)).isTrue();
        assertThat(account.balance()).isEqualTo(150);
    }

    @Test
    void transfersInBothDirectionsFinishAndKeepTheTotal() throws InterruptedException {
        var a = new DeadlockExample.Account(1, 500);
        var b = new DeadlockExample.Account(2, 300);
        DeadlockExample.transferBothWays(a, b, 20_000);
        assertThat(a.balance).isEqualTo(500);
        assertThat(b.balance).isEqualTo(300);
    }

    @Test
    void aTransferToTheSameAccountIsRefused() {
        var a = new DeadlockExample.Account(1, 500);
        assertThatIllegalArgumentException().isThrownBy(() -> DeadlockExample.transfer(a, a, 1));
    }

    @Test
    void theQueueKeepsTheOrderEvenWhenItIsSmall() throws InterruptedException {
        List<String> orders = IntStream.range(0, 500).mapToObj(i -> "order " + i).toList();
        assertThat(BlockingQueueExample.sendAndReceive(orders, 2)).isEqualTo(orders);
        assertThat(BlockingQueueExample.sendAndReceive(List.of(), 1)).isEmpty();
    }

    @Test
    void aTaskFailureAppearsOnlyThroughItsFuture() throws Exception {
        assertThat(ExecutorExample.squares(List.of(3, 1, 2))).containsExactly(9, 1, 4);
        assertThat(ExecutorExample.failureOf(() -> 1)).isEqualTo("none");
        assertThat(ExecutorExample.failureOf(() -> {
            throw new IllegalStateException("down");
        })).isEqualTo("down");
    }

    @Test
    void aFailedCallGivesTheFallback() {
        var user = CompletableFuture.completedFuture("Asha");
        assertThat(ExecutorExample.summary(user, CompletableFuture.completedFuture(2)).join()).isEqualTo("Asha has 2 orders");
        assertThat(ExecutorExample.summary(user, CompletableFuture.failedFuture(new IllegalStateException())).join())
                .isEqualTo("summary not available");
    }
}
