import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

public class MoveFileHDFS {
    public static void main(String[] args) throws IOException {
        String srcPath = args[0];
        String dstPath = args[1];

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path src = new Path(srcPath);
        Path dst = new Path(dstPath);
        if (!fs.rename(src, dst)) {
            fs.close();
            throw new IOException("移动失败，请检查源路径、目标路径及目标父目录: " + src + " -> " + dst);
        }
        fs.close();
    }
}
