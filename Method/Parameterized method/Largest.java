class Largest
{
	public static String m1(int a ,int b, int c)
	{
		
		System.out.println(a>b&&a>c?"a is largest":b>c&&b>a?"b is largest":"c is largest");
		return "Khushi Verma";
         
	}
	public static void main(String [] args)
	{
		m1(15, 12, 13);
		m1(30, 29, 25);
		m1(45, 31, 35);

              // by directly
		m1(5, 2, 3);

              // by printing statement
		System.out.println(m1(32, 15, 13));

              // by variable
		String x = m1(10, 9, 8);
		System.out.println(x);
		System.out.println(x);
	}
}