import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class AppendFileHDFS {
    public static void main(String[] args) throws IOException {
        String hdfsFile = args[0];
        String contentFile = args[1];
        boolean appendToEnd = Boolean.parseBoolean(args[2]);

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path path = new Path(hdfsFile);

        byte[] newContent = Files.readAllBytes(Paths.get(contentFile));

        if (appendToEnd) {
            FSDataOutputStream out = fs.append(path);
            out.write(newContent);
            out.close();
        } else {
            FSDataInputStream in = fs.open(path);
            byte[] oldContent = org.apache.hadoop.io.IOUtils.readFullyToByteArray(in);
            in.close();
            FSDataOutputStream out = fs.create(path, true);
            out.write(newContent);
            out.write(oldContent);
            out.close();
        }

        fs.close();
    }
}
