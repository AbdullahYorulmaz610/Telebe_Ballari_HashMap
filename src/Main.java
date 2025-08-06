import java.util.HashMap;

public class Main {
    public static void main(String[] args) {
        // HashMap yaradırıq - bu bizim tələbələrin adları və ballarını saxlayacaq
        HashMap<String, Integer> studentScores = new HashMap<>();

        // Bəzi tələbələri əlavə edirik
        studentScores.put("Ali", 85);
        studentScores.put("Ayşə", 92);
        studentScores.put("Məhəmməd", 78);
        studentScores.put("Günel", 96);
        studentScores.put("Rəşad", 83);

        // Test edirik
        System.out.println("=== Tələbə İmtahan Balları ===");

        // Mövcud tələbələri yoxlayırıq
        checkStudent(studentScores, "Ali");
        checkStudent(studentScores, "Ayşə");
        checkStudent(studentScores, "Cavid");  // Bu mövcud deyil
        checkStudent(studentScores, "Günel");
        checkStudent(studentScores, "Orxan");  // Bu da mövcud deyil
    }

    // Bu metod tələbə adını qəbul edib balını qaytarır
    public static void checkStudent(HashMap<String, Integer> studentScores, String studentName) {
        // Yoxlayırıq ki, tələbə HashMap-də varmı
        if (studentScores.containsKey(studentName)) {
            // Varsa, balını alırıq
            Integer score = studentScores.get(studentName);
            System.out.println(studentName + " - Bal: " + score);
        } else {
            // Yoxsa, xəta mesajı göstəririk
            System.out.println(studentName + " - Tələbə tapılmadı");
        }
    }
}