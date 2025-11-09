class Program1{
	public static void main(String [] args)
	{
		String str="Developer";
		
		System.out.println(str.charAt(3));
		System.out.println(str.length());
		System.out.println(str.toCharArray());
		
		char[] ch=str.toCharArray();
		for(int i=0;i<ch.length;i++){
			System.out.println(ch[i]);
		}
		
		System.out.println(str.contains("Deve"));// true
		System.out.println(str.startsWith("Deve"));// true
		System.out.println(str.endsWith("loper"));// true
		
		
		//indexof()  lastIndexOf()  
		System.out.println(str.indexOf('p'));
		System.out.println(str.lastIndexOf('p'));
		
		
		
		
		
		
		
	}
}