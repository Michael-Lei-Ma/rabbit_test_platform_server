package com.rabbit.utils;

import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;

public final class FormulaUtils {
    private static final BigDecimal one = new BigDecimal("1");
    /**
     * 加法
     * @param b1
     * @param b2
     * @return
     */
    public static BigDecimal calcAdd(BigDecimal b1, BigDecimal b2) {
        return b1.add(b2);
    }

    public static BigDecimal calcAdd(BigDecimal b1, BigDecimal b2, BigDecimal b3) {
        return b1.add(b2).add(b3);
    }
    /**
     * 减法
     * @param b1
     * @param b2
     * @return
     */
    public static BigDecimal calcSubtract(BigDecimal b1, BigDecimal b2) {
        if (b1.compareTo(BigDecimal.ZERO) == 0 || b2.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return b1.subtract(b2);
    }
    /**
     * 减法
     * @param b1
     * @param b2
     * @return
     */
    public static BigDecimal calcSub(BigDecimal b1, BigDecimal b2) {
        if (b1 == null){
            b1 =BigDecimal.ZERO;
        }
        if (b2 == null){
            b2 =BigDecimal.ZERO;
        }
        return b1.subtract(b2);
    }


    /**
     * 除法
     * @param b1
     * @param b2
     * @return
     */
    public static BigDecimal calcRate(BigDecimal b1, BigDecimal b2){
        if (b1.compareTo(BigDecimal.ZERO) == 0 || b2.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO;
        }
        return b1.divide(b2, 4, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * 百分比
     * @param b1
     * @return
     */
    public static String calcRatePercent(BigDecimal b1, BigDecimal b2){
        if (b1.compareTo(BigDecimal.ZERO) == 0|| b2.compareTo(BigDecimal.ZERO) == 0) {
            return BigDecimal.ZERO + "%";
        }
        BigDecimal value = b1.divide(b2, 4, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(100));
        return StringUtils.join(value.setScale(2, BigDecimal.ROUND_HALF_UP),"%");
    }

    /**
     * 提供精确的小数位四舍五入处理。
     *
     * @param v     需要四舍五入的数字
     * @param scale 小数点后保留几位
     * @return 四舍五入后的结果
     */
    public static double round(BigDecimal v, int scale) {
        if (scale < 0) {
            throw new IllegalArgumentException("The scale must be a positive integer or zero");
        }
        return v.divide(one, scale, BigDecimal.ROUND_HALF_UP).doubleValue();
    }

    /**
     * 提供精确的小数位四舍五入处理。
     *
     * @param v     需要四舍五入的数字
     * @param scale 小数点后保留几位
     * @return 四舍五入后的结果
     */
    public static BigDecimal roundBigDecimal(BigDecimal v, int scale) {
        if (scale < 0) {
            throw new IllegalArgumentException("The scale must be a positive integer or zero");
        }
        if (v == null){
            return BigDecimal.ZERO;
        }
        return v.divide(one, scale, BigDecimal.ROUND_HALF_UP);
    }

    /**
     * 判断是否为0
     * @param v
     * @return
     */
    public static boolean isZero(BigDecimal v){
        return v.compareTo(BigDecimal.ZERO) == 0;
    }

    /**
     * 判断是否为0
     * @param v
     * @return
     */
    public static boolean isEqu(BigDecimal v,BigDecimal v1){
        return v.compareTo(v1) == 0;
    }


}
