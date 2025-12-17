public class JSF_DAY1 {
    public static void main(String[]args) {
		
//		for(int i =0 ; i<5 ; i++) {
//		System.out.println("Hello World ");
		
	
//      for(int i =0 ; i<5 ; i++) {
//       System.out.println(" * ");
//	}
//	
//	}
		
//		for(int i =0 ; i<5 ; i++) {
//		       System.out.print(" * ");
//			}
//			
//			}
		
		// for(int i =0 ; i<5 ; i++) {
		// 	System.out.println();
		// 	for(int j =0; j<5 ; j++)
	    //    System.out.print(" * ");
		// 	}
			 
		
		
		    int n = 5;
			 for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {

                
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
		
	     
			
	 		
}
}