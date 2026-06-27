public class A3a {
    public static void main(String[] args){
        System.out.println("String input="+args[0]);
        int i=Integer.parseInt(args[1]);
        System.out.println("Int Input:"+i);
        char c=args[2].charAt(0);
        System.out.println("char Input:"+c);
        byte b=Byte.parseByte(args[3]);
        System.out.println("Byte Input:"+b);
        float f=Float.parseFloat(args[4]);
        System.out.println("Float Input:"+f);
        double d=Double.parseDouble(args[5]);
        System.out.println("Double Input:"+args[5]);
        long l=Long.parseLong(args[6]);
        System.out.println("Long Input:"+args[6]);
    }   
}
