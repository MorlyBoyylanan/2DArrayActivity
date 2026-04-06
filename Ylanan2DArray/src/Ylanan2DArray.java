

public class Ylanan2DArray {
	public static void main(String[]args) {

		int[][] numbers = {{120,250,789,7}, {58,79,31,87,},{ 8,1,2,3,},{99,98,97,96}};
		System.out.println("Print the array in table form");
		table(numbers);
		for(int i = 0; i < numbers.length;i++) {
			for(int j = 0; j < numbers[i].length; j++) {
				if(numbers[i][j] == 1) {
					System.out.println("\nNumber 1 is found ar indces " + i + " and " + j);
					numbers[2][1] = 50;
				}

			}

		}
		System.out.println("\nUpdated 2D Array where number 1 is changed to 50: ");
		table(numbers);

		System.out.println("\nUpdated 2D Array where row 2 is all zero: ");
		for(int i = 0; i < numbers.length;i++) {
			for(int j = 0; j < numbers[i].length; j++) {
				numbers[1][j] = 0;	
			}
		}
		table(numbers);
	}

	public static void table(int[][] numbers) {
		for(int i = 0; i < numbers.length;i++) {
			System.out.print("[ ");
			for(int j = 0; j < numbers[i].length; j++) {

				System.out.print(numbers[i][j] + " ");

			}

			System.out.println("]");
		}
	}
}

