package mission;

/**
 * 실제 '운동화' 상품을 나타내는 클래스입니다.
 * 이 클래스는 운동화의 구체적인 정보(SneakersInfo)를 가지고 있습니다.
 */
public class Sneakers {
    // 운동화의 정보(특징, 가격 등)를 담고 있는 SneakersInfo 객체
    private SneakersInfo sneakersInfo;

    /**
     * Sneakers 객체를 생성하는 생성자입니다.
     * @param sneakersInfo 이 운동화가 가질 정보(특징, 가격 등)를 담은 객체
     */
    public Sneakers(SneakersInfo sneakersInfo) {
        this.sneakersInfo = sneakersInfo;
    }

    /**
     * 이 운동화의 정보를 반환하는 메서드입니다.
     * @return 운동화 정보(SneakersInfo) 객체
     */
    public SneakersInfo getSneakersInfo() {
        return sneakersInfo;
    }
}
