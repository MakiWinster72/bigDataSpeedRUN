import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

public class CreateDeleteDirHDFS {
    public static void main(String[] args) throws IOException {
        String dirPath = args[0];
        boolean create = Boolean.parseBoolean(args[1]);
        boolean recursive = args.length > 2 && Boolean.parseBoolean(args[2]);

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path path = new Path(dirPath);

        if (create) {
            if (!fs.exists(path) && !fs.mkdirs(path)) {
                throw new IOException("无法创建目录: " + path);
            }
        } else if (!fs.delete(path, recursive)) {
            throw new IOException("目录不存在、非空且未启用递归删除，或删除失败: " + path);
        }
        fs.close();
    }
}
