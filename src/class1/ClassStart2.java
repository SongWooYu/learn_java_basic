package class1;

public class ClassStart2 {
// ClassStart1.java의 문제점은 학생 하나씩 추가되거나 삭제될 때마다 한 줄씩 지워야 한다는 단점이 있었음, 그렇기에 배열을 이용하여 해결했지만 또 다른 문제로 데이터 관리의 어려움이 있음
    public static void main(String[] args) {
        String[] studentNames = {"학생1", "학생2", "학생3", "학생4"};
        int [] studentAges = {15, 16, 17, 20};
        int []  studentGrades = {90, 80, 92, 60};

        for (int i = 0; i < studentNames.length; i++) {
            System.out.println("이름:" + studentNames[i] + " 나이:" + studentAges[i] + " 성적:" + studentGrades[i]);
        }
    }

}
