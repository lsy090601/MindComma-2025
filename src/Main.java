import java.util.Scanner;
import java.io.*;

// 부모 클래스 (테스트 결과 저장)
class TestResult {
    protected int total;
    protected int[] scores;

    public TestResult() {
        this.scores = new int[7];
        this.total = 0;
    }

    public void setScore(int idx, int score) {
        this.scores[idx] = score;
        this.total += score;
    }

    public int getTotal() {
        return total;
    }

    public void show() {
        System.out.println("테스트 결과: " + total + "점");
    }
}

// 자식 클래스 (TestResult 상속)
class PsychResult extends TestResult {
    private boolean risk;

    public PsychResult() {
        super();
        this.risk = false;
    }

    @Override
    public void show() {
        // 6번이나 7번 문항이 4점 이상이면 위험
        if (scores[5] >= 4 || scores[6] >= 4) {
            risk = true;
        }

        if (risk) {
            System.out.println("==============================");
            System.out.println("🚨 지금 마음이 많이 힘들 수 있어요.");
            System.out.println("혼자 견디지 않아도 돼요. 꼭 믿을 수 있는 어른이나 친구에게 이야기해주세요.");
            System.out.println("📞 자살예방상담 1393 / 청소년전화 1388 (24시간 무료상담 가능)");
            System.out.println("https://youtu.be/VMYdXcISdp0?si=ywTnis3osyguV76J");
            System.out.println("==============================");
        } else if (total < 8) {
            System.out.println("==============================");
            System.out.println("✨ 마음이 안정된 상태예요! 요즘 스스로를 잘 돌보고 있네요");
            System.out.println("그래도 가끔은 쉬어가며, 지금의 평온함을 오래 지켜주세요.");
            System.out.println("오늘은 자신에게 잘하고 있어!라고 말해보는 건 어때요?");
            System.out.println("기분이 더 좋아질 거에요!!");
            System.out.println("==============================");
        } else if (total < 20) {
            System.out.println("==============================");
            System.out.println("⚠️ 조금 지친 신호가 보여요.");
            System.out.println("이번 주는 충분한 휴식과 대화로 마음을 다독여주세요 💭");
            System.out.println("https://www.youtube.com/watch?v=PrqwxkBB0DA&t=20s");
            System.out.println("==============================");
        } else {
            System.out.println("==============================");
            System.out.println("🚨 스트레스가 많이 쌓인 상태예요.");
            System.out.println("지금 바로 주변 어른이나 친구에게 이야기해보세요.");
            System.out.println("혼자 감당하지 않아도 돼요");
            System.out.println("==============================");
        }
    }
}

// 파일 관리 클래스
class FileManager {
    private String fileName = "mindcomma_history.txt";

    // 파일에서 기록 불러오기
    public int load(int[] history) {
        int cnt = 0;
        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;
            while ((line = br.readLine()) != null && cnt < 10) {
                history[cnt] = Integer.parseInt(line.trim());
                cnt++;
            }
            br.close();
            System.out.println("✅ 이전 기록 " + cnt + "개를 불러왔어요!");
        } catch (FileNotFoundException e) {
            // 파일이 없으면 그냥 넘어감
        } catch (IOException e) {
            System.out.println("⚠️ 기록을 불러오는 중 오류가 발생했어요.");
        } catch (NumberFormatException e) {
            System.out.println("⚠️ 파일 형식이 올바르지 않아요.");
        }
        return cnt;
    }

    // 파일에 기록 저장하기
    public void save(int[] history, int cnt) {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(fileName));
            for (int i = 0; i < cnt; i++) {
                bw.write(history[i] + "\n");
            }
            bw.close();
            System.out.println("✅ 기록이 저장되었어요!");
        } catch (IOException e) {
            System.out.println("⚠️ 기록을 저장하는 중 오류가 발생했어요.");
        }
    }

    // 기록 보여주기
    public void showList(int[] history, int cnt) {
        if (cnt == 0) {
            System.out.println("아직 테스트를 진행하지 않았어요. 먼저 's'를 선택해서 테스트를 해보세요! 😊");
        } else if (cnt == 1) {
            System.out.println("테스트 기록이 1개만 있어서 비교할 수 없어요 😭");
        } else {
            System.out.println("총 " + cnt + "번의 테스트를 진행했어요!");
            System.out.println();

            for (int i = 0; i < cnt; i++) {
                System.out.print((i + 1) + "번째 : " + history[i] + "점");

                if (i > 0) {
                    int diff = history[i] - history[i - 1];
                    if (diff > 0) {
                        System.out.print(" (+" + diff + "점 ⬆️)");
                    } else if (diff < 0) {
                        System.out.print(" (" + diff + "점 ⬇️)");
                    } else {
                        System.out.print(" (변화 없음 ➡️)");
                    }
                }
                System.out.println();
            }

            System.out.println();

            int first = history[0];
            int last = history[cnt - 1];
            int diff = last - first;

            if (diff > 0) {
                System.out.println("📈 첫 테스트보다 " + diff + "점 올랐어요.");
                System.out.println("스트레스가 늘어난 것 같아요. 조금 더 자신을 돌봐주세요.");
            } else if (diff < 0) {
                System.out.println("📉 첫 테스트보다 " + Math.abs(diff) + "점 낮아졌어요!");
                System.out.println("마음이 좋아지고 있어요! 이 상태를 잘 유지해보세요 💚");
            } else {
                System.out.println("📊 첫 테스트와 비슷한 상태를 유지하고 있어요.");
            }
        }
    }
}

// 메인 클래스
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==============================");
        System.out.println("MindComma");
        System.out.println("고등학생들을 위한 심리 진단 서비스");
        System.out.println("==============================");

        int[] history = new int[10];
        int cnt = 0;
        FileManager fm = new FileManager();

        cnt = fm.load(history);
        System.out.println();

        while (true) {
            System.out.println("메뉴 구성 : 자가 진단 테스트 시작 = s | 사용자 이전 기록 보기 = r | 서비스 종료 = e");
            System.out.print("메뉴를 선택해 MindComma를 실행해보세요 => ");
            String menu = sc.nextLine();
            System.out.println();

            if (menu.equals("s")) {
                System.out.println("==============================");
                System.out.println("자가 진단 테스트 시작(힘든건 죄가 아니에요, 솔직한 답변이 당신을 가장 잘 이해해줍니다)");
                System.out.println("==============================");

                PsychResult res = new PsychResult();

                System.out.println("1. 선생님이나 주변 어른들과 편하게 이야기할 수 없다고 느끼나요?");
                System.out.println("1점: 전혀 아니다 | 2점: 아니다 | 3점: 보통이다 | 4점: 그렇다 | 5점: 매우 그렇다");
                System.out.print("답변 : ");
                res.setScore(0, sc.nextInt());
                sc.nextLine();
                System.out.println();

                System.out.println("2. 최근 걱정이나 불안 때문에 잠을 설친 적이 있나요?");
                System.out.println("1점: 전혀 아니다 | 2점: 아니다 | 3점: 보통이다 | 4점: 그렇다 | 5점: 매우 그렇다");
                System.out.print("답변 : ");
                res.setScore(1, sc.nextInt());
                sc.nextLine();
                System.out.println();

                System.out.println("3. 다른 사람과 나를 자주 비교하는 편인가요?");
                System.out.println("1점: 전혀 아니다 | 2점: 아니다 | 3점: 보통이다 | 4점: 그렇다 | 5점: 매우 그렇다");
                System.out.print("답변 : ");
                res.setScore(2, sc.nextInt());
                sc.nextLine();
                System.out.println();

                System.out.println("4. 진로 선택이나 성적 때문에 압박감을 받나요?");
                System.out.println("1점: 전혀 아니다 | 2점: 아니다 | 3점: 보통이다 | 4점: 그렇다 | 5점: 매우 그렇다");
                System.out.print("답변 : ");
                res.setScore(3, sc.nextInt());
                sc.nextLine();
                System.out.println();

                System.out.println("5. 혼자 있는 시간이 외롭다고 느끼나요?");
                System.out.println("1점: 전혀 아니다 | 2점: 아니다 | 3점: 보통이다 | 4점: 그렇다 | 5점: 매우 그렇다");
                System.out.print("답변 : ");
                res.setScore(4, sc.nextInt());
                sc.nextLine();
                System.out.println();

                System.out.println("6. 가끔 사라지고 싶다거나 존재하지 않았으면 좋겠다고 느끼나요?");
                System.out.println("1점: 전혀 아니다 | 2점: 아니다 | 3점: 보통이다 | 4점: 그렇다 | 5점: 매우 그렇다");
                System.out.print("답변 : ");
                res.setScore(5, sc.nextInt());
                sc.nextLine();
                System.out.println();

                System.out.println("7. 힘들 때 스스로를 해치고 싶다는 충동을 느낀 적이 있나요?");
                System.out.println("1점: 전혀 아니다 | 2점: 아니다 | 3점: 보통이다 | 4점: 그렇다 | 5점: 매우 그렇다");
                System.out.print("답변 : ");
                res.setScore(6, sc.nextInt());
                sc.nextLine();
                System.out.println();

                res.show();

                if (cnt < 10) {
                    history[cnt] = res.getTotal();
                    cnt++;
                    fm.save(history, cnt);
                } else {
                    System.out.println("⚠️ 최대 10개의 기록만 저장할 수 있어요. 더 이상 저장되지 않습니다.");
                }

                System.out.println();
                System.out.println("정신 건강 테스트가 마무리 됐어요! 우리 모두 자기를 종종 돌아보아요");
                System.out.println();

            } else if (menu.equals("r")) {
                System.out.println("==============================");
                System.out.println("사용자의 이전 기록을 찾아볼게요!");
                System.out.println("==============================");
                fm.showList(history, cnt);
                System.out.println("==============================");
                System.out.println();

            } else if (menu.equals("e")) {
                System.out.println("==============================");
                System.out.println("MindComma를 이용해주셔서 감사해요! 💙");
                System.out.println("언제든 다시 돌아와주세요.");
                System.out.println("당신의 마음 건강을 응원합니다!");
                System.out.println("==============================");
                break;

            } else {
                System.out.println("잘못된 입력이에요. s, r, e 중 하나를 입력해주세요!");
                System.out.println();
            }
        }

        sc.close();
    }
}