package javatutorials.lesson07_finalandvarargs;

class CommandLineArgs
{
    public static void main(String[] args)
    {
    	System.out.println("main");
        for(int i=0;i< args.length;i++)
        {
        
            
            System.out.println(args[i]);
       
        }
    }
}