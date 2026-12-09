class Marksheet {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of 3 subjects: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        int total = a + b + c;
        float per = total / 3.0f;

        System.out.println("Total = " + total);
        System.out.println("Percentage = " + per + "%");

        if (a >= 35 && b >= 35 && c >= 35)
            System.out.println("Pass");
        else
            System.out.println("Fail");

        sc.close();
    }
}