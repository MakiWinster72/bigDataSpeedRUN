import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

/**
 * 创建或删除 HDFS 目录（删除时可递归）。
 *
 * 用法：CreateDeleteDirHDFS <HDFS目录> <true=创建|false=删除> [true=递归删除]
 * 对应 shell 命令：hdfs dfs -mkdir -p 目录 / hdfs dfs -rm -r 目录
 */
public class CreateDeleteDirHDFS {
    public static void main(String[] args) throws IOException {
        // 解析命令行参数
        String dirPath = args[0];
        boolean create = Boolean.parseBoolean(args[1]);
        // 第三个参数可选，仅删除时用于控制是否递归
        boolean recursive = args.length > 2 && Boolean.parseBoolean(args[2]);

        // 获取 HDFS 文件系统客户端
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path path = new Path(dirPath);

        if (create) {
            // 创建目录（mkdirs 会自动创建所有不存在的父目录）
            if (!fs.exists(path) && !fs.mkdirs(path)) {
                throw new IOException("无法创建目录: " + path);
            }
        } else if (!fs.delete(path, recursive)) {
            // 删除目录；recursive=true 才能删除非空目录
            throw new IOException("目录不存在、非空且未启用递归删除，或删除失败: " + path);
        }
        fs.close();
    }
}
