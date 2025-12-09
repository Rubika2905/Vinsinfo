class Palindrome {
    public static void main(String[] args) {
        String str="Apple";
        String rev="";
        for(int i=0;i<str.length();i++)
          rev=str.charAt(i) +rev;
        if(str.equals(rev)) {
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
    }
}