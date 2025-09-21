package mission;

/**
 * 운동화 포장(배송)에 대한 정보(소요 기간, 비용)를 담는 클래스입니다.
 * 이 클래스는 데이터만 가지고 있으며, 특정 로직을 수행하지는 않습니다.
 */
public class SneakerPackageInfo {

    // 배송에 소요되는 기간(일)을 저장하는 변수
    private int daysForDeliver;
    // 배송 비용을 저장하는 변수
    private int cost;

    /**
     * SneakerPackageInfo 객체를 생성하는 생성자입니다.
     * @param daysForDeliver 배송 소요 기간(일)
     * @param cost 배송 비용
     */
    public SneakerPackageInfo(int daysForDeliver, int cost) {
        this.daysForDeliver = daysForDeliver;
        this.cost = cost;
    }

    /**
     * 배송 소요 기간을 반환하는 메서드입니다.
     * @return 배송 소요 기간(일)
     */
    public int getDaysForDeliver() {
        return daysForDeliver;
    }

    /**
     * 배송 비용을 반환하는 메서드입니다.
     * @return 배송 비용
     */
    public int getCost() {
        return cost;
    }
}
