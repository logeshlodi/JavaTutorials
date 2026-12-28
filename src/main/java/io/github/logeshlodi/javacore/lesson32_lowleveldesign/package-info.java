/**
 * Lesson 32: low-level design (LLD) case studies, the "design a parking lot" round of SDET and developer
 * interviews. Each program follows the same steps: requirements, entities, relationships, the pattern that fits,
 * and the use cases a tester would check, which are also the tests in {@code LowLevelDesignTest}.
 *
 * <ul>
 *   <li>{@link io.github.logeshlodi.javacore.lesson32_lowleveldesign.ParkingLotExample}: entities and an enum,
 *       a fee strategy, finding a free spot.</li>
 *   <li>{@link io.github.logeshlodi.javacore.lesson32_lowleveldesign.VendingMachineExample}: the State pattern.</li>
 *   <li>{@link io.github.logeshlodi.javacore.lesson32_lowleveldesign.LruCacheExample}: a cache that forgets the
 *       least recently used entry.</li>
 *   <li>{@link io.github.logeshlodi.javacore.lesson32_lowleveldesign.RateLimiterExample}: a token bucket, with
 *       a clock the test controls.</li>
 * </ul>
 *
 * <p>The choice of case studies follows the "awesome-low-level-design" problem list by Ashish Pratap Singh
 * (GPL-3.0); the designs and code here are this repository's own.
 */
package io.github.logeshlodi.javacore.lesson32_lowleveldesign;
