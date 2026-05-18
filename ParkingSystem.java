class ParkingSystem {

    enum CarType {
        BIG(1), MEDIUM(2), SMALL(3);

        final int code;

        CarType(int code) {
            this.code = code;
        }

        static CarType from(int code) {
            for (CarType type : values()) {
                if (type.code == code) return type;
            }
            throw new IllegalArgumentException("Invalid car type code: " + code);
        }
    }

    private final int[] spaces; // index 与 CarType.code 对齐：[0]=unused, [1]=BIG, [2]=MEDIUM, [3]=SMALL

    public ParkingSystem(int big, int medium, int small) {
        spaces = new int[]{0, big, medium, small};
    }

    public boolean addCar(int carType) {
        CarType type = CarType.from(carType);
        if (spaces[type.code] <= 0) return false;
        spaces[type.code]--;
        return true;
    }
}
