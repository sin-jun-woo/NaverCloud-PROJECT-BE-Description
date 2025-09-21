package mission;

/**
 *  운동화 주문 시나리오를 실행하는 메인 클래스입니다.
 *
 *  - 필수 인스턴스 생성:
 *    Customer, Staff, DeliveryManager 객체를 생성하여 시나리오를 시작합니다.
 *
 *  - 정보 은닉:
 *    각 클래스는 자신의 역할에 필요한 정보만 가집니다.
 *    - Customer: 자신의 현금(cache)과 배송 주문 선호 여부(likeDelivery)
 *    - Staff: 자신의 매출(salesAmount), Nike 운동화 정보, 매장 재고 보유 여부
 *    - DeliveryManager: 자신의 매출(salesAmount), Nike 운동화 정보, 포장(배송) 정보
 */
public class OrderSneakersSituation {
    public static void main(String[] args) {
        // --- 시나리오 설정을 위한 변수들 ---
        // 이 값들을 변경하여 다양한 상황을 테스트해볼 수 있습니다.

        // 1. 손님 관련 설정
        boolean isCustomerLikeDelivery = true; // 손님의 배송 주문 선호 여부 (true: 선호, false: 비선호)
        long customerCache = 100_000; // 손님이 가진 초기 현금

        // 2. 운동화 상품 정보 설정
        String nikeSneakersFeature = "편안함"; // 신발 특징 (예: 안정감, 편안함, 가벼움 등)
        long nikeSneakersPrice = 80_000; // 운동화 가격
        boolean havingNikeSneakersInStore = false; // 매장 내 운동화 재고 여부 (true: 재고 있음, false: 재고 없음)

        // 3. 배송 관련 정보 설정
        int daysForDeliver = 3; // 배송 소요 기간(일)
        int costForDeliver = 15_000; // 배송비

        // --- 객체 생성 및 초기화 ---
        // 위에서 설정한 변수들을 바탕으로 시나리오에 필요한 객체들을 생성합니다.

        // 운동화 정보와 배송 정보를 담는 객체 생성
        SneakersInfo nikeSneakersInfo = new SneakersInfo(nikeSneakersFeature, nikeSneakersPrice);
        SneakerPackageInfo sneakerPackageInfo = new SneakerPackageInfo(daysForDeliver, costForDeliver);

        // 손님(Customer) 객체 생성 및 초기화
        Customer customer = new Customer();
        customer.setCache(customerCache);
        customer.setLikeDelivery(isCustomerLikeDelivery);

        // 직원(Staff) 객체 생성 및 초기화
        Staff staff = new Staff();
        staff.setSalesAmount(100_000); // 직원의 초기 매출
        staff.setNikeSneakerInfo(nikeSneakersInfo);
        staff.setHavingNikeSneakersInStore(havingNikeSneakersInStore);

        // 배송 담당자(DeliveryManager) 객체 생성 및 초기화
        DeliveryManager deliveryManager = new DeliveryManager();
        deliveryManager.setSalesAmount(100_000); // 배송 담당자의 초기 매출
        deliveryManager.setNikeSneakerInfo(nikeSneakersInfo);
        deliveryManager.setPackageInfo(sneakerPackageInfo);


        // --- 시나리오 시작 ---

        // 1. 손님이 직원에게 운동화 정보를 물어봅니다.
        customer.askNikeSneakersToStaff(staff);
        long nikePrice = customer.askAndGetSneakerPriceFormStaff(staff);

        // 2. 손님이 운동화 가격을 감당할 수 있는지 확인합니다.
        if (!customer.isAffordable(nikePrice)) {
            customer.sayBye(); // 돈이 부족하면 구매를 포기하고 떠납니다.
            return; // 프로그램 종료
        }

        // 3. 직원이 매장 재고를 확인하고, 재고 유무에 따라 다른 프로세스를 진행합니다.
        if (staff.checkHavingNikeSneakersInStore()) {
            // 3-1. [재고가 있는 경우] 매장에서 바로 구매를 진행합니다.
            customer.sayOrder();
            staff.sayPayment(nikePrice);
            long cache = customer.makePayment(nikePrice); // 손님이 신발 값을 지불합니다.
            staff.addSalesAmount(cache); // 직원의 매출이 증가합니다.

            Sneakers nikeSneakers = staff.offerNikeSneakers(); // 직원이 신발을 건네줍니다.
            customer.wearSneakers(nikeSneakers); // 손님이 신발을 신어봅니다.
            return; // 시나리오 종료
        }

        // 4. [재고가 없는 경우] 배송 주문으로 넘어갑니다.
        // 손님이 배송을 선호하는지 확인합니다.
        if (!customer.isLikeDelivery()) {
            customer.sayBye(); // 배송을 원하지 않으면 구매를 포기하고 떠납니다.
            return; // 프로그램 종료
        }

        // 5. 손님이 배송 주문을 결정합니다.
        customer.sayOrder();
        staff.sayPayment(nikePrice);
        long cache = customer.makePayment(nikePrice); // 손님이 신발 값을 먼저 지불합니다.
        staff.addSalesAmount(cache); // 직원의 매출이 증가합니다.

        // 6. 직원이 배송 담당자에게 배송 정보를 요청하고 손님에게 안내합니다.
        SneakerPackageInfo nikeSneakerPackageInfo = staff.orderNikeSneakersToDeliverManage(deliveryManager);
        staff.sayNikePackageInfo(nikeSneakerPackageInfo);
        long deliverCost = staff.calculateDeliveryCost(nikeSneakerPackageInfo);

        // 7. 손님이 배송비를 감당할 수 있는지 확인합니다.
        if (!customer.isAffordable(deliverCost)) {
            // 7-1. [배송비가 부담되는 경우] 환불을 요청합니다.
            customer.requireRefund();
            long refundCache = staff.returnRefund(cache); // 직원이 신발 값을 환불해줍니다.
            customer.getRefund(refundCache); // 손님이 환불 금액을 받습니다.
            customer.sayBye(); // 구매를 포기하고 떠납니다.
            return; // 프로그램 종료
        }

        // 8. [배송비를 감당할 수 있는 경우] 배송 절차를 계속 진행합니다.
        customer.sayOrder();
        SneakerPackage sneakerPackage = deliveryManager.makeSneakerPackage(); // 배송 담당자가 신발을 포장/배송 처리합니다.
        long deliveryCost = customer.askAndGetDeliverCostFromDeliveryManager(deliveryManager); // 손님이 배송비를 다시 확인합니다.
        deliveryManager.sayPayment(deliveryCost); // 배송 담당자가 배송비 결제를 요청합니다.

        long cachePackage = customer.makePayment(deliveryCost); // 손님이 배송비를 지불합니다.
        deliveryManager.addSalesAmount(cachePackage); // 배송 담당자의 매출이 증가합니다.

        // 9. 배송이 완료되고 손님이 신발을 신어봅니다.
        customer.wearSneakers(sneakerPackage.beUnBoxed());
    }
}
