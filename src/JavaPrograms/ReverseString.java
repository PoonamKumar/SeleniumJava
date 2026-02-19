package JavaPrograms;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input="Good Morning";
		String reversed="";
		for (int i=input.length()-1;i>=0;i--)
		{
			reversed+=input.charAt(i);
		}
		System.out.println("REversed String is:"+reversed);

	}

}
