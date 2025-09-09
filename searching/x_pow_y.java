class x_pow_y {
    public boolean isPowerOfAnother(int X, int Y) {
        if (X == 1) {
            return Y == 1;
        }

        long prod = 1;
        for (int i = 1; i <= 30; i++) {
            prod *= X;
            if (prod == Y) {
                return true;
            }
            if (prod > Y) {
                break;
            }
        }

        return false;
    }
}
