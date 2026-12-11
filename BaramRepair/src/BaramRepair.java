import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

public class BaramRepair {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Queue<String> repairQueue = new ArrayDeque<>();

        System.out.println("=== 부여성 대장간 ===");
        System.out.println("대장장이: 장비를 맡기면 접수한 순서대로 수리해 주겠소!");

        while (true) {
            System.out.println("\n========== 메뉴 ==========");
            System.out.println("1. 장비 수리 접수");
            System.out.println("2. 다음 장비 수리");
            System.out.println("3. 다음 수리 장비 확인");
            System.out.println("4. 전체 대기 목록");
            System.out.println("0. 종료");
            System.out.print("메뉴 선택 > ");

            String menu = scanner.nextLine();

            if (menu.equals("1")) {
                System.out.print("수리할 장비 이름 > ");
                String equipment = scanner.nextLine();

                if (equipment.isEmpty()) {
                    System.out.println("장비 이름을 입력해 주세요.");
                    continue;
                }

                repairQueue.offer(equipment);

                System.out.println(
                        "[" + equipment + "] 수리 접수 완료!"
                );
                System.out.println(
                        "현재 대기 장비: " + repairQueue.size() + "개"
                );

            } else if (menu.equals("2")) {
                if (repairQueue.isEmpty()) {
                    System.out.println("수리할 장비가 없습니다.");
                    continue;
                }

                String equipment = repairQueue.poll();

                System.out.println(
                        "대장장이: [" + equipment + "] 수리 완료!"
                );
                System.out.println(
                        "남은 대기 장비: " + repairQueue.size() + "개"
                );

            } else if (menu.equals("3")) {
                if (repairQueue.isEmpty()) {
                    System.out.println("대기 중인 장비가 없습니다.");
                    continue;
                }

                String equipment = repairQueue.peek();

                System.out.println(
                        "다음 수리 장비: [" + equipment + "]"
                );

            } else if (menu.equals("4")) {
                if (repairQueue.isEmpty()) {
                    System.out.println("대기 목록이 비어 있습니다.");
                    continue;
                }

                System.out.println("\n=== 수리 대기 목록 ===");

                int order = 1;

                for (String equipment : repairQueue) {
                    System.out.println(
                            order + "번째: " + equipment
                    );

                    order++;
                }

            } else if (menu.equals("0")) {
                System.out.println("대장장이: 다음에 또 오시오!");
                break;

            } else {
                System.out.println("메뉴에 있는 번호를 입력해 주세요.");
            }
        }

        scanner.close();
    }
}