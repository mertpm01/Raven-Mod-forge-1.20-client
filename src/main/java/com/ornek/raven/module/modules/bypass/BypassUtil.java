package com.ornek.raven.module.modules.bypass;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Temel bypass utility sınıfı
 * Açık kaynak projeler için timing ve randomizasyon yardımcıları
 */
public class BypassUtil {
    
    private static final Random random = new Random();
    
    /**
     * Belirli bir aralıkta rastgele gecikme ekler
     * @param min Minimum gecikme (ms)
     * @param max Maximum gecikme (ms)
     */
    public static void randomDelay(int min, int max) {
        try {
            Thread.sleep(min + random.nextInt(max - min + 1));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * İnsan benzeri rastgele değer üretir
     * @param base Temel değer
     * @param variance Varyans yüzdesi (0.0 - 1.0)
     * @return Rastgele değiştirilmiş değer
     */
    public static double humanize(double base, double variance) {
        double offset = (ThreadLocalRandom.current().nextDouble() * 2 - 1) * variance;
        return base * (1 + offset);
    }
    
    /**
     * Belirli bir olasılıkla true döner
     * @param chance Olasılık (0.0 - 1.0)
     * @return Rastgele boolean
     */
    public static boolean chance(double chance) {
        return ThreadLocalRandom.current().nextDouble() < chance;
    }
    
    /**
     * Tick bazlı zamanlama kontrolü
     * @param ticks Geçen tick sayısı
     * @param interval Kontrol aralığı
     * @return Interval'e ulaşıldıysa true
     */
    public static boolean shouldExecute(int ticks, int interval) {
        return ticks % interval == 0;
    }
    
    /**
     * Rastgele interval ile zamanlama
     * @param ticks Geçen tick sayısı
     * @param minInterval Minimum interval
     * @param maxInterval Maximum interval
     * @return Rastgele interval'e ulaşıldıysa true
     */
    public static boolean shouldExecuteRandom(int ticks, int minInterval, int maxInterval) {
        int randomInterval = minInterval + random.nextInt(maxInterval - minInterval + 1);
        return ticks % randomInterval == 0;
    }
    
    /**
     * Değeri belirli bir aralıkta sınırlar
     * @param value Değer
     * @param min Minimum
     * @param max Maximum
     * @return Sınırlanmış değer
     */
    public static double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
    
    /**
     * İki değer arasında linear interpolation
     * @param start Başlangıç değeri
     * @param end Bitiş değeri
     * @param progress İlerleme (0.0 - 1.0)
     * @return Interpolate edilmiş değer
     */
    public static double lerp(double start, double end, double progress) {
        return start + (end - start) * clamp(progress, 0.0, 1.0);
    }
    
    /**
     * Gaussian (normal) dağılım ile rastgele değer
     * @param mean Ortalama değer
     * @param stdDev Standart sapma
     * @return Gaussian dağılımlı rastgele değer
     */
    public static double gaussian(double mean, double stdDev) {
        return mean + random.nextGaussian() * stdDev;
    }
    
    /**
     * İnsan benzeri tıklama gecikmesi (CPS için)
     * @param targetCPS Hedef CPS
     * @return Milisaniye cinsinden gecikme
     */
    public static long getClickDelay(double targetCPS) {
        double baseDelay = 1000.0 / targetCPS;
        return (long) humanize(baseDelay, 0.15);
    }
}
