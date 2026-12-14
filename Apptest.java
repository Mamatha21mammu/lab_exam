public class Apptest{
  public static void main(String[] args){
    int a=15;
    int b=15;
    int sum=a+b;
    System.out.println("testing java application");
System.out.println("value of sum" +sum );
  if(sum==30){
System.out.println("test passed");
  }
    else{
      throw new RuntimeException("test failed");
    }
  }
}
