package mylab.book.control;

import mylab.book.entity.*;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class StatisticsAnalyzer {

    private String getPublicationType(Publication pub) {
        if (pub instanceof Novel) return "소설";
        if (pub instanceof Magazine) return "잡지";
        if (pub instanceof ReferenceBook) return "참고서";
        return "기타";
    }

    public void printStatistics(Publication[] publications) {
        DecimalFormat df = new DecimalFormat("#,###.##");
        
        System.out.println("\n===== 출판물 통계 분석 =====");
        
        // 1. 타입별 평균 가격
        Map<String, Double> sumMap = new HashMap<>();
        Map<String, Integer> countMap = new HashMap<>();
        for (Publication p : publications) {
            String type = getPublicationType(p);
            sumMap.put(type, sumMap.getOrDefault(type, 0.0) + p.getPrice());
            countMap.put(type, countMap.getOrDefault(type, 0) + 1);
        }
        System.out.println("1. 타입별 평균 가격:");
        for (String type : sumMap.keySet()) {
            System.out.println("   - " + type + ": " + df.format(sumMap.get(type) / countMap.get(type)) + "원");
        }

        // 2. 출판물 유형 분포
        System.out.println("\n2. 출판물 유형 분포:");
        for (String type : countMap.keySet()) {
            double ratio = (countMap.get(type) / (double) publications.length) * 100;
            System.out.println("   - " + type + ": " + df.format(ratio) + "%");
        }

        // 3. 특정 연도 출판물 비율
        int count2007 = 0;
        for (Publication p : publications) {
            if (p.getPublishDate().startsWith("2007")) count2007++;
        }
        double ratio2007 = (count2007 / (double) publications.length) * 100;
        System.out.println("\n3. 2007년에 출판된 출판물 비율: " + df.format(ratio2007) + "%");
    }
}