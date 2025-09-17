package MerchantGuide;

public enum Roman {
    I("I", 1),
    V("V", 5),
    X("X", 10),
    L("L", 50),
    C("C", 100),
    D("D", 500),
    M("M", 1000);

    private int value;
    private String display;
    Roman(String display, int value) {
        this.display = display;
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public String getDisplay() {
        return display;
    }
}
