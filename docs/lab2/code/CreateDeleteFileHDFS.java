import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

public class CreateDeleteFileHDFS {
    public static void main(String[] args) throws IOException {
        String filePath = args[0];
        boolean create = Boolean.parseBoolean(args[1]);

        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path path = new Path(filePath);

        if (create) {
            Path parent = path.getParent();
            if (parent != null && !fs.exists(parent) && !fs.mkdirs(parent)) {
                throw new IOException("无法创建父目录: " + parent);
            }
            try (FSDataOutputStream ignored = fs.create(path, true)) {
                // 创建空文件；文件已存在时覆盖为空文件
            }
        } else if (!fs.delete(path, false)) {
            throw new IOException("文件不存在或删除失败: " + path);
        }
        fs.close();
    }
}
