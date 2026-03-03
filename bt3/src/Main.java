//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    double[] scores = {6.5, 8.0, 4.5};

    System.out.print("Danh sách điểm: ");
    for (int i = 0; i < scores.length; i++) {
        System.out.print(scores[i]);
        if (i < scores.length - 1) {
            System.out.print(", ");
        }
    }
    System.out.println();

    double avg = ScoreUtils.calculateAverage(scores);

    System.out.println(">> Kết quả xử lý:");
    System.out.printf("- Điểm trung bình cả lớp: %.2f%n", avg);

    for (double s : scores) {
        if (ScoreUtils.checkPass(s)) {
            System.out.println("- Điểm " + s + ": Đạt");
        } else {
            System.out.println("- Điểm " + s + ": Trượt");
        }
    }

}
