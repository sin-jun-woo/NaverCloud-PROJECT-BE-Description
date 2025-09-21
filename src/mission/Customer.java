package mission;

/**
 * 손님(Customer)의 역할과 행동을 정의하는 클래스입니다.
 */
public class Customer {
    // 손님의 배송 선호 여부를 저장하는 변수
    private boolean likeDelivery;
    // 손님이 가진 현금을 저장하는 변수
    private long cache;
    // 손님의 현재 기분을 저장하는 변수
    private String myFeeling;

    /**
     * Customer 객체 생성자입니다.
     * 객체가 처음 생성될 때 기분을 "보통"으로 초기화합니다.
     */
    public Customer() {
        this.myFeeling = "보통";
    }

    /**
     * 특정 금액을 지불할 수 있는지 확인하는 메서드입니다.
     * @param cacheRequired 필요한 금액
     * @return 현재 가진 현금이 필요한 금액보다 많거나 같으면 true, 아니면 false를 반환합니다.
     */
    public boolean isAffordable(long cacheRequired) {
        return this.cache >= cacheRequired;
    }

    /**
     * 손님이 배송을 선호하는지 여부를 반환합니다.
     * @return 배송을 선호하면 true, 아니면 false를 반환합니다.
     */
    public boolean isLikeDelivery() {
        return likeDelivery;
    }

    /**
     * 구매를 포기하고 작별 인사를 하는 메서드입니다.
     * 현재 기분과 남은 잔액을 출력합니다.
     */
    public void sayBye() {
        System.out.printf("손님: 아.. 그럼, 다음에 올게요~ 기분이 %s 이고, 잔액 %d 남았습니다.\n", this.myFeeling, this.cache);
    }

    /**
     * 주문을 계속 진행하겠다는 의사를 표현하는 메서드입니다.
     */
    public void sayOrder() {
        System.out.println("손님: 네 좋네요, 주문 계속 진행할게요.");
    }

    /**
     * 직원(Staff)에게 Nike 운동화 정보를 물어보는 메서드입니다.
     * @param staff 정보를 물어볼 직원 객체
     */
    public void askNikeSneakersToStaff(Staff staff) {
        System.out.println("손님: Nike 운동화에 대해서 알려주세요");
        // 직원의 정보 안내 메서드를 호출합니다.
        staff.answerNikeSneakersInfo();
    }

    /**
     * 직원(Staff)에게 운동화 가격을 물어보고 가격 정보를 반환받는 메서드입니다.
     * @param staff 가격을 물어볼 직원 객체
     * @return 운동화 가격
     */
    public long askAndGetSneakerPriceFormStaff(Staff staff) {
        return staff.answerNikeSneakerPrice();
    }

    /**
     * 배송 담당자(DeliveryManager)에게 배송비를 물어보고 비용 정보를 반환받는 메서드입니다.
     * @param deliveryManager 비용을 물어볼 배송 담당자 객체
     * @return 배송 비용
     */
    public long askAndGetDeliverCostFromDeliveryManager(DeliveryManager deliveryManager) {
        return deliveryManager.answerDeliveryCost();
    }

    /**
     * 상품 가격을 지불하는 메서드입니다.
     * @param nikePrice 지불할 금액
     * @return 실제로 지불한 금액
     */
    public long makePayment(long nikePrice) {
        this.cache -= nikePrice; // 가진 현금에서 상품 가격만큼 차감합니다.
        return nikePrice; // 지불한 금액을 반환합니다.
    }

    /**
     * 손님의 배송 선호 여부를 설정합니다.
     * @param likeDelivery 배송 선호 여부 (true/false)
     */
    public void setLikeDelivery(boolean likeDelivery) {
        this.likeDelivery = likeDelivery;
    }

    /**
     * 손님의 초기 현금을 설정합니다.
     * @param cache 설정할 현금 액수
     */
    public void setCache(long cache) {
        this.cache = cache;
    }

    /**
     * 구매한 운동화를 신어보는 메서드입니다.
     * @param sneakers 신어볼 운동화 객체
     */
    public void wearSneakers(Sneakers sneakers) {
        this.myFeeling = "좋음"; // 기분이 '좋음'으로 바뀝니다.
        System.out.printf("손님: 이 신발은 %s 의 특징이 느껴지네요, 기분이 %s 이고, 잔액 %d 남았습니다.\n"
                ,sneakers.getSneakersInfo().getFeature(), this.myFeeling, this.cache);
    }

    /**
     * 배송비가 비싸서 환불을 요청하는 메서드입니다.
     */
    public void requireRefund() {
        System.out.println("손님: 배송료가 너무 비싸네요, 신발 가격 환불 해주세요");
    }

    /**
     * 환불받은 금액을 자신의 현금에 더하는 메서드입니다.
     * @param cache 환불받은 금액
     */
    public void getRefund(long cache) {
        this.cache += cache;
    }
}
