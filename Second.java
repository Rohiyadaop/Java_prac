public  class  Second{
    void func(int  n ){
        for(int i =0  ;i<n ; i++){
        for(int j =0  ;j<i; j++){
            System.out.print( "*");
        }
            System.out.println();
        
        }
    }
    public static void main(String [] args){
        System.out.println("hello rohit");
        Second obj = new Second() ; 
        obj.func(5);
    }
}