package ss08;

import java.util.Scanner;

public class main {
    static class Student {
        private String id;
        private String name;
        private double score;

        public Student() {
        }

        public Student(String id, String name, double score) {
            this.id = id;
            this.name = name;
            this.score = score;
        }

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getScore() {
            return score;
        }

        public void setScore(double score) {
            this.score = score;
        }

        public String getRank() {
            if (score >= 8.0) {
                return "Gioi";
            } else if (score >= 6.5) {
                return "Kha";
            } else {
                return "Trung Binh";
            }
        }

        public void displayInfo() {
            System.out.println("ID: " + id);
            System.out.println("Name: " + name);
            System.out.println("Score: " + score);
            System.out.println("Rank: " + getRank());
            System.out.println("------------------------");
        }

    }
    static Student[] students;
    static int count;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("QUẢN LÝ ĐIỂM SINH VIÊN");
            System.out.println("1. Nhập danh sách sinh viên");
            System.out.println("2. Hiển thị danh sách sinh viên");
            System.out.println("5. Thoát");
            System.out.print("Chọn chức năng: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // xử lý trôi lệnh

            switch (choice) {
                case 1:

                    break;
                case 2:

                    break;
                case 5:
                    System.out.println("Thoát chương trình!");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 5);
    }

}


