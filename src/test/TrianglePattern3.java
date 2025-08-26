package test;

public class TrianglePattern3 {

	public static void main(String[] args) {
		System.out.println("Triangle Pattern 3");
		int n=5;
		for(int i=1;i<=n;i++) {
			for(int j=i;j<n;j++) {
				System.out.print(" ");
			}
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println("");
		}
		System.out.println("Triangle pattern 3 end");
	}

}



/*
 for(i=1;i<=n;i++){
 	for{j=i;j<n;j++){
 		System.out.print(" ");
 	}
 	for{j=1;j<=i;j++){
 		System.out.print("*");
 	}
 }
 
 for(i=n;i>=1;i--){
 	for{j=i;j<n;j++){
 		System.out.print(" ");
 	}
 	for{j=1;j<=i;j++){
 		System.out.print("*");
 	}
 }

*/