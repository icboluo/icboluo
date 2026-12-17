package com.icboluo.datastructure;

import java.util.List;

/**
 * 女生身体、作息与健康指标。
 * 单独成文件存放，方便大模型直接读取该女生数据。
 */
public class FemaleMetrics {

    /**
     * 女生档案：女 / 165cm / 60kg / 29岁
     * 在火车上上班，上三天休三天，昼夜颠倒，车上睡眠不好；代谢差、排便不规律（不爱上厕所、有点便秘）、有点脱发；
     * 不爱吃蔬菜和猪肉，爱吃水果、辣条
     */
    public static final PersonalMetrics.PersonalProfile HER = new PersonalMetrics.PersonalProfile(
            "女", 165, 60, 29,
            List.of(),
            List.of(),
            List.of(
                    "在火车上上班",
                    "上三天休三天",
                    "上班期间昼夜颠倒",
                    "在火车上睡眠不好",
                    "不爱吃蔬菜和猪肉，爱吃水果、辣条"
            ),
            List.of(
                    "代谢差",
                    "不爱上厕所，时间长可以3天不上",
                    "有点便秘，在车上时更容易",
                    "有点脱发",
                    "毛孔较大，上班的时候容易长痘"
            )
    );

    public static void main(String[] args) {
        HER.print();
    }
}
