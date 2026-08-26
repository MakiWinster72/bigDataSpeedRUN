import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class DownloadFileHDFS {
    public static void main(String[] args) throws IOException {
        String hdfsFile = args[0];
        String localFile = args[1];

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path hPath = new Path(hdfsFile);
        Path lPath = new Path(localFile);

        int suffix = 0;
        while (Files.exists(Paths.get(lPath.toString()))) {
            suffix++;
            lPath = new Path(localFile + "_new" + (suffix == 1 ? "" : suffix));
        }

        fs.copyToLocalFile(false, hPath, lPath, true);
        fs.close();
    }
}
