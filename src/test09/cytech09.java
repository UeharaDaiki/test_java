package test09;

public class cytech09 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ
		
		int[][] scores = {
							{34,34,56,17},
							{85,31,83,13},
							{93,17,34,68},
							{93,17,34,68},
							{83,13,63,76}
						 };
		String[] students = {"学生1","学生2","学生3","学生4","学生5"};
		String[] subjects = {"国語","数学","理科","社会"};
		
		for(int i=0; i<scores.length; i++) {
			System.out.println(students[i] + "の点数は、");
			for(int j=0; j<scores[i].length; j++) {
				System.out.print(subjects[j] + "が" + scores[i][j] + "点 ");
			}
			System.out.println("\n");
		}
	}

}
