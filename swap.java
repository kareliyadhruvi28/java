
class swap {
    public static void main(String[] args) {
        int a = 10, b = 20, c;

        c = a;
        a = b;
        b = c;

        System.out.println(a);
        System.out.println(c);
		c=a;
		
		System.out.println(a);
		System.out.println(b);
		a=b;
		
		System.out.println(b);
		System.out.println(c);
		b=c;
		
    }
}
