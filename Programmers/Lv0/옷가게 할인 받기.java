/*
문제에 대해서 조건이 몇 만원 이상일 때, 할인율이 얼마가 적용이 되는지에 대해 나와있음.

문제에서 표기된 조건에만 집중하는 것이 아닌 그 외 그 조건에 부합하지 않는 케이스도 자동적으로 고려하는 습관을 가질 겄1
ex) 할인율이 적용 안되는 케이스

*/

class Solution {
    public int solution(int price) {
        double discount = 0;
        
        if(price >= 500000) discount = 0.8;
        else if(price >= 300000) discount = 0.9;
        else if(price >= 100000) discount = 0.95;
        else return price;
        
        return (int) (price * discount);
    }
}
