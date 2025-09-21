package mission;

/**
 * 배송 담당자(DeliveryManager)의 역할과 행동을 정의하는 클래스입니다.
 */
public class DeliveryManager {
    // 배송 담당자의 매출 금액을 저장하는 변수
    private long salesAmount;
    // 배송할 Nike 운동화 정보를 저장하는 변수
    private SneakersInfo nikeSneakerInfo;
    // 운동화 포장(배송) 정보를 저장하는 변수
    private SneakerPackageInfo sneakerPackageInfo;

    /**
     * 배송 담당자의 초기 매출 금액을 설정합니다.
     * @param salesAmount 설정할 매출 금액
     */
    public void setSalesAmount(long salesAmount) {
        this.salesAmount = salesAmount;
    }

    /**
     * 배송할 Nike 운동화 정보를 설정합니다.
     * @param nikeSneakerInfo 설정할 운동화 정보 객체
     */
    public void setNikeSneakerInfo(SneakersInfo nikeSneakerInfo) {
        this.nikeSneakerInfo = nikeSneakerInfo;
    }

    /**
     * 운동화 포장(배송) 정보를 설정합니다.
     * @param sneakerPackageInfo 설정할 포장 정보 객체
     */
    public void setPackageInfo(SneakerPackageInfo sneakerPackageInfo) {
        this.sneakerPackageInfo = sneakerPackageInfo;
    }

    /**
     * 직원(Staff)에게 포장(배송) 정보를 전달합니다.
     * @return 운동화 포장 정보 객체
     */
    public SneakerPackageInfo getPackageInfo() {
        return sneakerPackageInfo;
    }

    /**
     * 운동화를 포장하여 SneakerPackage 객체를 생성하고 반환합니다.
     * 이 메서드는 배송이 완료되었음을 알리고, 실제 운동화가 담긴 포장 객체를 생성하는 과정을 시뮬레이션합니다.
     * @return 포장된 운동화 객체 (SneakerPackage)
     */
    public SneakerPackage makeSneakerPackage() {
        System.out.println("배송 담당자: Sneaker 배송 완료되었습니다.");
        // 배송할 운동화 객체를 생성합니다.
        Sneakers nikeSneakers = new Sneakers(nikeSneakerInfo);
        // 운동화를 담을 포장 객체를 생성합니다.
        SneakerPackage sneakerPackage = new SneakerPackage();
        // 포장 객체에 운동화를 넣습니다.
        sneakerPackage.setSneakers(nikeSneakers);
        return sneakerPackage;
    }

    /**
     * 고객에게 배송비 결제를 안내합니다.
     * @param payment 결제할 배송비 금액
     */
    public void sayPayment(long payment) {
        System.out.printf("배송 담당자: 고객님 배송 결제 도와드리겠습니다. %d 입니다.\n", payment);
    }

    /**
     * 결제받은 배송비를 매출에 더합니다.
     * @param cachePackage 결제받은 금액
     */
    public void addSalesAmount(long cachePackage) {
        this.salesAmount += cachePackage;
    }

    /**
     * 고객에게 배송비를 알려줍니다.
     * @return 배송 비용
     */
    public long answerDeliveryCost() {
        return sneakerPackageInfo.getCost();
    }
}
