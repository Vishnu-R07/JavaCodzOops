/*
 
        THROWS ------> It is used beside the method.
        THROW  ------> It is used inside the method.

 */



public class ThrowAndThrows {
    public static void main(String args[]){
        //int i = 0;
        int i = 30;
        int j = 20;
        int result = 0;

        try{
            result = j/i;
            if(result == 0){
                throw new MyException("Default value");
            }
        }
        catch(MyException e){
            System.out.println("I don't print zero : " + e);
        }
        catch(ArithmeticException e){
            System.out.println("SOmething went wrong : " + e);
        }
        catch(Exception e ){
            System.out.println("This is the esception : " + e);
        }
        System.out.println("Result : " + result);
    }
}

class MyException extends Exception{
    public MyException(String str){
        super(str);
    }
}
