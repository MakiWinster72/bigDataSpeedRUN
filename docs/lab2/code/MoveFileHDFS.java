import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

/**
 * 移动（重命名）HDFS 文件或目录。
 *
 * 用法：MoveFileHDFS <源路径> <目标路径>
 * 对应 shell 命令：hdfs dfs -mv 源路径 目标路径
 */
public class MoveFileHDFS {
    public static void main(String[] args) throws IOException {
        // 解析命令行参数
        String srcPath = args[0];  // 源路径
        String dstPath = args[1];  // 目标路径

        // 获取 HDFS 文件系统客户端
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path src = new Path(srcPath);
        Path dst = new Path(dstPath);

        // rename 即移动；失败时抛出带提示的异常
        if (!fs.rename(src, dst)) {
            fs.close();
            throw new IOException("移动失败，请检查源路径、目标路径及目标父目录: " + src + " -> " + dst);
        }
        fs.close();
    }
}
