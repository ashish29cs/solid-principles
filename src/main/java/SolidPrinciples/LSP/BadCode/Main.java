class Main
{
    public static void main(String[] args)
    {
        File file = new ReadOnlyFile();
        file.read();
        file.write(); // throwing an exception, Violating the LSP
    }

}