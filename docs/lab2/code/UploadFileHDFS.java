import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * 上传本地文件到 HDFS；目标已存在时可覆盖或追加。
 *
 * 用法：UploadFileHDFS <本地文件> <HDFS目标路径> <true=追加|false=覆盖>
 * 对应 shell 命令：hdfs dfs -put -f 本地文件 目标路径 / hdfs dfs -appendToFile 本地文件 目标路径
 */
public class UploadFileHDFS {
    public static void main(String[] args) throws IOException {
        // 解析命令行参数
        String localPath = args[0];  // 本地源文件
        String hdfsPath = args[1];   // HDFS 目标路径
        boolean append = Boolean.parseBoolean(args[2]); // 目标已存在时是否追加

        // 获取 HDFS 文件系统客户端
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path hPath = new Path(hdfsPath);

        if (fs.exists(hPath)) {
            // 目标已存在
            if (append) {
                // 追加模式：读本地内容，写入 HDFS 文件末尾
                FSDataOutputStream out = fs.append(hPath);
                byte[] content = Files.readAllBytes(Paths.get(localPath));
                out.write(content);
                out.close();
            } else {
                // 覆盖模式：copyFromLocalFile 的第二个参数 true 表示允许覆盖
                fs.copyFromLocalFile(false, true, new Path(localPath), hPath);
            }
        } else {
            // 目标不存在：直接上传
            fs.copyFromLocalFile(new Path(localPath), hPath);
        }
        fs.close();
    }
}
