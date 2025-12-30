class WritableFile extends ReadableFile implements Writable
{
    @Override
    public void write() {
        System.out.println("Writing to WritableFile");
    }


}