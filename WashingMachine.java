class WashingMachine {
    static boolean isRunning;

    static boolean onoroff() {
        if (isRunning == false) {
            isRunning = true;
            System.out.println("The Washing Machine is started...");
        } else if (isRunning == true) {
            isRunning = false;
            System.out.println("The Washing Machine is stopped...");
        }
        return isRunning;
    }
}
