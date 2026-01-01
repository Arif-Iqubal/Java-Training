class StringOperations{
	
	public static void main (String[] args){
		
		
		String s1 = "Arif Iqubal";
		String s2 = "arif iqubal";
		
		System.out.println("The length of String 1 is : " + s1.length());
		System.out.println("The String 1 in lower case is : " + s1.toLowerCase());
		System.out.println("The String 1 in upper case is : " + s1.toUpperCase());
		System.out.println("The char at position 3 in string 1 is : " + s1.charAt(3));
		System.out.println("is String s1 equal to s2 : " + s1.equals(s2));
		System.out.println("is String s1 equal to s2 (not case sensitive) : " + s1.equalsIgnoreCase(s2));
		System.out.println("The String 1 start with : " + s1.startsWith("i"));
		System.out.println("The String 1 ends with : " + s1.endsWith("I"));
		 
		
		
	}
	
	
	
}