import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

/**
 * 创建或删除 HDFS 文件（创建时自动补齐父目录）。
 *
 * 用法：CreateDeleteFileHDFS <HDFS文件> <true=创建|false=删除>
 * 对应 shell 命令：hdfs dfs -mkdir -p 父目录 && hdfs dfs -touchz 文件 / hdfs dfs -rm 文件
 */
public class CreateDeleteFileHDFS {
    public static void main(String[] args) throws IOException {
        // 解析命令行参数
        String filePath = args[0];
        boolean create = Boolean.parseBoolean(args[1]);

        // 获取 HDFS 文件系统客户端
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path path = new Path(filePath);

        if (create) {
            // 若父目录不存在则先创建，再创建空文件（已存在则覆盖为空文件）
            Path parent = path.getParent();
            if (parent != null && !fs.exists(parent) && !fs.mkdirs(parent)) {
                throw new IOException("无法创建父目录: " + parent);
            }
            try (FSDataOutputStream ignored = fs.create(path, true)) {
                // 创建空文件；文件已存在时覆盖为空文件
            }
        } else if (!fs.delete(path, false)) {
            // 删除文件（非递归）
            throw new IOException("文件不存在或删除失败: " + path);
        }
        fs.close();
    }
}
