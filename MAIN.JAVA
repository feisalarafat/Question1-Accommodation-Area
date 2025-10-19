import java.util.Scanner;

class Area {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3]; // 3 lights

    public Area(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        occupants = Math.max(0, occupants - n);
    }

    public void switchLightOn(int num) {
        lights[num - 1] = true;
    }

    public void switchLightOff(int num) {
        lights[num - 1] = false;
    }

    public void reportStatus() {
        System.out.println("\n--- " + name + " Status Report ---");
        System.out.println("Occupants: " + occupants);
        for (int i = 0; i < lights.length; i++) {
            System.out.println("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
    }
}

class GymArea extends Area {
    public GymArea() {
        super("Gym Area");
    }
}

class SwimmingArea extends Area {
    public SwimmingArea() {
        super("Swimming Area");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Area gym = new GymArea();
        Area swimming = new SwimmingArea();
        Area activeArea = gym; // default

        boolean running = true;
        while (running) {
            System.out.println("\n========== ACCOMMODATION AREA MENU ==========");
            System.out.println("S – Select active area (G = Gym, P = Swimming)");
            System.out.println("W – Add occupants");
            System.out.println("X – Remove occupants");
            System.out.println("Y – Switch ON a light (1–3)");
            System.out.println("Z – Switch OFF a light (1–3)");
            System.out.println("R – Report status");
            System.out.println("Q – Quit");
            System.out.print("Enter command: ");
            String choice = sc.nextLine().trim().toUpperCase();

            switch (choice) {
                case "S":
                    System.out.print("Select area (G=Gym, P=Swimming): ");
                    String area = sc.nextLine().trim().toUpperCase();
                    if (area.equals("G")) {
                        activeArea = gym;
                        System.out.println("Active area set to Gym.");
                    } else if (area.equals("P")) {
                        activeArea = swimming;
                        System.out.println("Active area set to Swimming.");
                    } else {
                        System.out.println("Invalid area! Please enter G or P.");
                    }
                    break;

                case "W":
                    int add = getValidInt(sc, "Enter number of occupants to ADD: ");
                    activeArea.addOccupants(add);
                    System.out.println(add + " occupants added to " + activeArea.name);
                    break;

                case "X":
                    int remove = getValidInt(sc, "Enter number of occupants to REMOVE: ");
                    activeArea.removeOccupants(remove);
                    System.out.println(remove + " occupants removed from " + activeArea.name);
                    break;

                case "Y":
                    int lightOn = getValidLight(sc, "Enter light number to switch ON (1–3): ");
                    activeArea.switchLightOn(lightOn);
                    System.out.println("Light " + lightOn + " switched ON in " + activeArea.name);
                    break;

                case "Z":
                    int lightOff = getValidLight(sc, "Enter light number to switch OFF (1–3): ");
                    activeArea.switchLightOff(lightOff);
                    System.out.println("Light " + lightOff + " switched OFF in " + activeArea.name);
                    break;

                case "R":
                    activeArea.reportStatus();
                    break;

                case "Q":
                    System.out.println("Exiting program... Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid command! Please try again.");
            }
        }
        sc.close();
    }

    private static int getValidInt(Scanner sc, String prompt) {
        int n;
        while (true) {
            try {
                System.out.print(prompt);
                n = Integer.parseInt(sc.nextLine().trim());
                if (n < 0) {
                    System.out.println("Enter a positive number!");
                    continue;
                }
                return n;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter an integer.");
            }
        }
    }

    private static int getValidLight(Scanner sc, String prompt) {
        int n;
        while (true) {
            try {
                System.out.print(prompt);
                n = Integer.parseInt(sc.nextLine().trim());
                if (n >= 1 && n <= 3) {
                    return n;
                } else {
                    System.out.println("Invalid light number! Must be 1–3.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter an integer between 1 and 3.");
            }
        }
    }
}
