public class Main {

    public static void testPPay(PPay pp) {
        System.out.println(pp.getCardOwnerName());
        System.out.println(pp.getCustCardNo());
        System.out.println(pp.getCardExpMonthDate());
        System.out.println(pp.getCVVNo());
        System.out.println(pp.getTotalAmount());
    }

    public static void main(String[] args) {
        MPay mPay = new MpayImpl();
        mPay.setCustomerName("Maria Silva");
        mPay.setCreditCardNo("1234567890123456");
        mPay.setCardExpMonth("12");
        mPay.setCardExpYear("2028");
        mPay.setCardCVVNo((short) 123);
        mPay.setAmount(250.75);

        PPay pPay = new MPayToPPayAdapter(mPay);

        testPPay(pPay);
    }
}