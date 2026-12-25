public class Hello{
    public static void main(String[] args){
        Hi obj=new Hi();
        int result=obj.sum();
        System.out.println("the result is " + result);
    }

}

class Hi{
    int sum(){
        int a=10;
        int b=20;
        return a+b;
    }
}
class hello{
    int sum(){
        int a=10;
        int b=20;
        return a+b;
    }

}
class subtract{
    int sub(){
        int a=10;
        int b=20;
        return a-b;
    }
}