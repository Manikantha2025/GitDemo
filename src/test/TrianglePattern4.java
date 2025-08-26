package test;

public class TrianglePattern4 {

	public static void main(String[] args) {
		System.out.println("Triangle Pattern 4");
		int n=5;
		for(int i=n;i>=1;i--) {
			for(int j=i;j<n;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println("");
		}
		System.out.println("Triangle pattern 4 end");
	}

}
