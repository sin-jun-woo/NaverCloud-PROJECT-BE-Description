package mission;

/**
 * 운동화의 정보(특징, 가격)를 담는 클래스입니다.
 * 이 클래스는 데이터만 가지고 있으며, 특정 로직을 수행하지는 않습니다. (데이터 객체)
 */
public class SneakersInfo {

    // 운동화의 특징을 저장하는 변수 (예: "편안함", "가벼움")
    private String feature;
    // 운동화의 가격을 저장하는 변수
    private long price;

    /**
     * SneakersInfo 객체를 생성하는 생성자입니다.
     * @param feature 운동화의 특징
     * @param price 운동화의 가격
     */
    public SneakersInfo(String feature, long price) {
        this.feature = feature;
        this.price = price;
    }

    /**
     * 운동화의 특징을 반환하는 메서드입니다.
     * @return 운동화 특징 (String)
     */
    public String getFeature() {
        return feature;
    }

    /**
     * 운동화의 가격을 반환하는 메서드입니다.
     * @return 운동화 가격 (long)
     */
    public long getPrice() {
        return price;
    }
}
