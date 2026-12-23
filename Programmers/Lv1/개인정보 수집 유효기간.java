import java.util.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class Solution {
    public int[] solution(String today, String[] terms, String[] privacies) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy.MM.dd");
        LocalDate nowDt = LocalDate.parse(today, formatter);
        
        List<Integer> answer = new ArrayList<>();
        Map<String, Integer> termMap = new HashMap<>();
        
        for(String term : terms) {
            String[] tmp = term.split(" ");
            termMap.put(tmp[0], Integer.valueOf(tmp[1]));
        }
        
        for(int i=0; i<privacies.length; i++) {
            String date = privacies[i].split(" ")[0];
            String type = privacies[i].split(" ")[1];
            
            LocalDate cmpDt = LocalDate.parse(date, formatter);
            
            cmpDt = cmpDt.plusMonths(termMap.get(type));
	            
            if(cmpDt.compareTo(nowDt) <= 0) {
                answer.add(i+1);
            } 
        }
        
        return answer.stream().mapToInt(Integer::intValue).toArray();
    }
}
