class Cashier {
    private final int n;
    private final int discount;
    private final int[] price;
    private int count;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        price = new int[201];

        for (int i = 0; i < products.length; ++i)
            price[products[i]] = prices[i];
    }

    public double getBill(int[] product, int[] amount) {
        double bill = 0;

        for (int i = 0; i < product.length; ++i)
            bill += price[product[i]] * amount[i];

        ++count;

        if (count == n) {
            count = 0;
            bill *= (100 - discount) / 100.0;
        }

        return bill;
    }
}
