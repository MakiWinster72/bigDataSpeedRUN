import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

/**
 * 查看 HDFS 文件的属性（权限、大小、修改时间、路径）。
 *
 * 用法：FileInfoHDFS <HDFS文件>
 * 对应 shell 命令：hdfs dfs -ls -d HDFS文件路径
 */
public class FileInfoHDFS {
    public static void main(String[] args) throws IOException {
        // 要查看属性的 HDFS 文件路径
        String hdfsFile = args[0];

        // 获取 HDFS 文件系统客户端
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        // 获取文件状态对象，并逐项打印属性
        FileStatus status = fs.getFileStatus(new Path(hdfsFile));
        System.out.println("权限: " + status.getPermission());
        System.out.println("大小: " + status.getLen());
        System.out.println("修改时间: " + status.getModificationTime());
        System.out.println("路径: " + status.getPath());

        fs.close();
    }
}
