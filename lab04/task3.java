package lab04;


class Mobile {
    String model;
    int ram;
    int storage;
    String os;

    Mobile(String m, int r, int s, String o) {
        model = m;
        ram = r;
        storage = s;
        os = o;
    }

    Mobile() {
        this("Unknown", 4, 32, "Android");
    }

    void show() {
        System.out.println("Model: " + model);
        System.out.println("RAM: " + ram + " GB");
        System.out.println("Storage: " + storage + " GB");
        System.out.println("OS: " + os);
        System.out.println();
    }

    public static void main(String[] args) {
        Mobile phone1 = new Mobile();
        Mobile phone2 = new Mobile("Samsung Galaxy S24", 12, 256, "Android");

        phone1.show();
        phone2.show();
    }
}
