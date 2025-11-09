class Test1{
	public static void main(String [] args){
		String s="non";
	   
	   if(isPallindrome(s)){
		   System.out.println("Pallindrome");
	   }else
	   {
		   System.out.println("Not Pallindrome");
		   
	   }



     }
	 public static boolean isPallindrome(String s)
	 
	 {
		 
		 String rev=new StringBuffer(s).reverse().toString();
	 
	      return s.equals(rev);
	 }
 }