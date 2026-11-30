package com.icboluo.datastructure;

import java.util.List;

/**
 * 女生身体、作息与健康指标。
 * 单独成文件存放，方便大模型直接读取该女生数据。
 */
public class FemaleMetrics {

    /**
     * 女生档案：女 / 165cm / 60kg / 29岁
     * 在火车上上班，上三天休三天，昼夜颠倒；车内易便秘、不爱吃蔬菜（水果正常）、有点脱发
     */
    public static final PersonalMetrics.PersonalProfile HER = new PersonalMetrics.PersonalProfile(
            "女", 165, 60, 29,
            List.of(),
            List.of(),
            List.of(
                    "在火车上上班",
                    "上三天休三天",
                    "上班期间昼夜颠倒",
                    "不爱吃蔬菜，水果吃得正常"
            ),
            List.of(
                    "在车上时容易便秘",
                    "有点脱发",
                    "毛孔较大，上班的时候容易长痘"
            )
    );

    public static void main(String[] args) {
        HER.print();
    }
}
