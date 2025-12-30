class Main
{
    public static void main(String[] args) {
        // LSP Good Code Example

        public void readAnyFile(Readable file)
        {
            file.read();
        }

        // ReadableFile can read
        ReadableFile readableFile = new ReadOnlyFile();
        readableFile.read();
        readAnyFile(readableFile);

        // WritableFile can read and write
        WritableFile writableFile = new WritableFile();
        writableFile.read();
        writableFile.write();
        readAnyFile(writableFile);

    }

}