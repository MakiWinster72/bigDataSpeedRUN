import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * 向 HDFS 文件开头或结尾追加内容。
 *
 * 用法：AppendFileHDFS <HDFS文件> <本地内容文件> <true=结尾|false=开头>
 * 对应 shell 命令：hdfs dfs -appendToFile 本地文件 HDFS文件路径（仅支持结尾追加）
 */
public class AppendFileHDFS {
    public static void main(String[] args) throws IOException {
        // 解析命令行参数
        String hdfsFile = args[0];       // 目标 HDFS 文件
        String contentFile = args[1];    // 存放新增内容的本地文件
        boolean appendToEnd = Boolean.parseBoolean(args[2]); // 是否追加到结尾

        // 获取 HDFS 文件系统客户端
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path path = new Path(hdfsFile);

        // 读取本地文件中的新增内容
        byte[] newContent = Files.readAllBytes(Paths.get(contentFile));

        if (appendToEnd) {
            // 结尾追加：打开追加流，直接写入新内容
            FSDataOutputStream out = fs.append(path);
            out.write(newContent);
            out.close();
        } else {
            // 开头追加：先读出旧内容，再把「新内容 + 旧内容」整体覆盖写回
            FSDataInputStream in = fs.open(path);
            byte[] oldContent = org.apache.hadoop.io.IOUtils.readFullyToByteArray(in);
            in.close();
            FSDataOutputStream out = fs.create(path, true);
            out.write(newContent);
            out.write(oldContent);
            out.close();
        }

        fs.close();
    }
}
