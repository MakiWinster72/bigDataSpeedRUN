import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class UploadFileHDFS {
    public static void main(String[] args) throws IOException {
        String localPath = args[0];
        String hdfsPath = args[1];
        boolean append = Boolean.parseBoolean(args[2]);

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path hPath = new Path(hdfsPath);

        if (fs.exists(hPath)) {
            if (append) {
                FSDataOutputStream out = fs.append(hPath);
                byte[] content = Files.readAllBytes(Paths.get(localPath));
                out.write(content);
                out.close();
            } else {
                fs.copyFromLocalFile(false, true, new Path(localPath), hPath);
            }
        } else {
            fs.copyFromLocalFile(new Path(localPath), hPath);
        }
        fs.close();
    }
}
