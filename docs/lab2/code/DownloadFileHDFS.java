import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * 将 HDFS 文件下载到本地；若本地文件已存在，自动改用 _new、_new2 等名称，避免覆盖。
 *
 * 用法：DownloadFileHDFS <HDFS文件> <本地文件>
 * 对应 shell 命令：hdfs dfs -get HDFS文件路径 本地路径
 */
public class DownloadFileHDFS {
    public static void main(String[] args) throws IOException {
        // 解析命令行参数
        String hdfsFile = args[0];   // HDFS 源文件
        String localFile = args[1];  // 本地目标文件

        // 获取 HDFS 文件系统客户端
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path hPath = new Path(hdfsFile);
        Path lPath = new Path(localFile);

        // 若目标已存在，依次尝试 localFile_new、localFile_new2……，直到找到不冲突的名称
        int suffix = 0;
        while (Files.exists(Paths.get(lPath.toString()))) {
            suffix++;
            lPath = new Path(localFile + "_new" + (suffix == 1 ? "" : suffix));
        }

        // 下载文件；最后一个参数 true 表示不生成 .crc 校验文件
        fs.copyToLocalFile(false, hPath, lPath, true);
        fs.close();
    }
}
