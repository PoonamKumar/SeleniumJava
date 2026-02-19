package JavaPrograms;

public class CountnumberofCharInString {

	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
		String input="Selenuim";
		int count=0;
		for(int i=input.length()-1;i>=0;i--) {
			count=count+1;
		}
System.out.println(count);
	}

}
