
class ExceptionHandling {
    static void fun()
    {
        try {
            throw new NullPointerException("This operation creates problem - user input wrong value");
        } finally {

        }
        /*catch (NullPointerException e) {
            System.out.println("Caught inside fun().");
            throw e;     // rethrowing the exception
        }*/
    }

    public static void main(String args[])
    {
        try {
            fun();
        } catch (NullPointerException e) {
            System.out.println("Caught in main.");
            System.out.println(e.getMessage());
        }

        System.out.println("i am in finally");

    }
}
