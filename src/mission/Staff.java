package mission;

/**
 * 직원(Staff)의 역할과 행동을 정의하는 클래스입니다.
 */
public class Staff {

    // 직원의 총 매출액을 저장하는 변수
    private long salesAmount;
    // 직원이 담당하는 Nike 운동화 정보를 저장하는 변수
    private SneakersInfo nikeSneakerInfo;
    // 매장에 Nike 운동화 재고가 있는지 여부를 저장하는 변수
    private boolean havingNikeSneakersInStore;

    /**
     * Staff 객체를 생성하는 기본 생성자입니다.
     */
    public Staff() {
    }

    /**
     * 직원의 초기 매출액을 설정합니다.
     * @param salesAmount 설정할 매출액
     */
    public void setSalesAmount(long salesAmount) {
        this.salesAmount = salesAmount;
    }

    /**
     * 직원이 담당할 Nike 운동화 정보를 설정합니다.
     * @param nikeSneakerInfo 설정할 운동화 정보 객체
     */
    public void setNikeSneakerInfo(SneakersInfo nikeSneakerInfo) {
        this.nikeSneakerInfo = nikeSneakerInfo;
    }

    /**
     * 매장의 운동화 재고 보유 여부를 설정합니다.
     * @param havingNikeSneakersInStore 재고가 있으면 true, 없으면 false
     */
    public void setHavingNikeSneakersInStore(boolean havingNikeSneakersInStore) {
        this.havingNikeSneakersInStore = havingNikeSneakersInStore;
    }

    /**
     * 매장에 운동화 재고가 있는지 확인하고 결과를 출력하는 메서드입니다.
     * @return 재고가 있으면 true, 없으면 false를 반환합니다.
     */
    public boolean checkHavingNikeSneakersInStore() {
        if (this.havingNikeSneakersInStore) {
            System.out.println("직원: 현재 매장에 재고가 존재 하네요. 바로 주문 진행가능합니다.");
        } else {
            System.out.println("직원: 현재 매장에 재고가 존재 하지않네요, 배송 주문 가능합니다.");
        }
        return havingNikeSneakersInStore;
    }

    /**
     * 고객에게 Nike 운동화의 특징과 가격 정보를 안내합니다.
     */
    public void answerNikeSneakersInfo() {
        System.out.printf("직원: 이 Nike 운동화는 %s 특징과 %d 가격을 가지고 있습니다.\n", nikeSneakerInfo.getFeature(), nikeSneakerInfo.getPrice());
    }

    /**
     * 고객에게 Nike 운동화의 가격을 알려줍니다.
     * @return 운동화 가격
     */
    public long answerNikeSneakerPrice() {
        return this.nikeSneakerInfo.getPrice();
    }

    /**
     * 고객에게 결제할 금액을 안내합니다.
     * @param payment 결제할 금액
     */
    public void sayPayment(long payment) {
        System.out.printf("직원: 고객님 신발 주문 도와드리겠습니다. %d 입니다.\n", payment);
    }

    /**
     * 결제받은 금액을 직원의 매출에 더합니다.
     * @param cache 결제받은 금액
     */
    public void addSalesAmount(long cache) {
        this.salesAmount += cache;
    }

    /**
     * 고객에게 제공할 Nike 운동화 객체를 생성하여 반환합니다.
     * @return 새로운 Sneakers 객체
     */
    public Sneakers offerNikeSneakers() {
        return new Sneakers(this.nikeSneakerInfo);
    }

    /**
     * 배송 담당자(DeliveryManager)에게 배송 주문을 하고, 배송 정보를 받아옵니다.
     * @param deliveryManager 배송을 담당할 객체
     * @return 배송 정보(SneakerPackageInfo) 객체
     */
    public SneakerPackageInfo orderNikeSneakersToDeliverManage(DeliveryManager deliveryManager) {
        return deliveryManager.getPackageInfo();
    }

    /**
     * 고객에게 배송 소요 기간과 비용을 안내합니다.
     * @param nikeSneakerPackageInfo 안내할 배송 정보
     */
    public void sayNikePackageInfo(SneakerPackageInfo nikeSneakerPackageInfo) {
        System.out.printf("직원: 고객님 배송은 %d 일 걸릴 예정이고, 배송 금액은 %d 소요되십니다.\n",
                nikeSneakerPackageInfo.getDaysForDeliver(), nikeSneakerPackageInfo.getCost());
    }

    /**
     * 배송 정보에서 배송비를 계산(추출)하여 반환합니다.
     * @param nikeSneakerPackageInfo 배송 정보 객체
     * @return 배송 비용
     */
    public long calculateDeliveryCost(SneakerPackageInfo nikeSneakerPackageInfo) {
        return nikeSneakerPackageInfo.getCost();
    }

    /**
     * 고객에게 금액을 환불 처리하는 메서드입니다.
     * 직원의 매출에서 환불액을 차감하고, 환불액을 반환합니다.
     * @param cache 환불해 줄 금액
     * @return 실제로 환불된 금액
     */
    public long returnRefund(long cache) {
        this.salesAmount -= cache;
        return cache;
    }
}
