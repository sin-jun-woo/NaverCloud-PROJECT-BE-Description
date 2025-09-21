package mission;

/**
 * 배송된 운동화 포장을 나타내는 클래스입니다.
 * 이 클래스는 내부에 실제 운동화(Sneakers) 객체를 포함합니다.
 */
public class SneakerPackage {

    // 포장 안에 들어있는 운동화 객체를 저장하는 변수
    private Sneakers sneakers;

    /**
     * SneakerPackage 객체를 생성하는 기본 생성자입니다.
     */
    public SneakerPackage() {
    }

    /**
     * 포장 안에 운동화를 넣는 메서드입니다.
     * @param sneakers 포장할 운동화 객체
     */
    public void setSneakers(Sneakers sneakers) {
        this.sneakers = sneakers;
    }

    /**
     * 포장을 열어(Unboxing) 안에 있는 운동화를 꺼내는 메서드입니다.
     * @return 포장 안에 있던 운동화(Sneakers) 객체
     */
    public Sneakers beUnBoxed() {
        return sneakers;
    }
}
