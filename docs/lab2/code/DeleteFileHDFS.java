import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

/**
 * 删除 HDFS 中的单个文件。
 *
 * 用法：DeleteFileHDFS <HDFS文件>
 * 对应 shell 命令：hdfs dfs -rm HDFS文件路径
 */
public class DeleteFileHDFS {
    public static void main(String[] args) throws IOException {
        // 要删除的 HDFS 文件路径
        String hdfsFile = args[0];

        // 获取 HDFS 文件系统客户端
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path path = new Path(hdfsFile);

        // 删除文件；delete 第二个参数 false 表示不递归
        if (!fs.delete(path, false)) {
            fs.close();
            throw new IOException("文件不存在或删除失败: " + path);
        }
        fs.close();
    }
}
