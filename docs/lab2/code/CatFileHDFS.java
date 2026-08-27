import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

/**
 * 将 HDFS 文件内容输出到终端。
 *
 * 用法：CatFileHDFS <HDFS文件>
 * 对应 shell 命令：hdfs dfs -cat HDFS文件路径
 */
public class CatFileHDFS {
    public static void main(String[] args) throws IOException {
        // 要查看的 HDFS 文件路径
        String hdfsFile = args[0];

        // 获取 HDFS 文件系统客户端
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        // 打开输入流，并把内容复制到标准输出；最后参数 false 表示不自动关闭输入流
        FSDataInputStream in = fs.open(new Path(hdfsFile));
        org.apache.hadoop.io.IOUtils.copyBytes(in, System.out, conf, false);
        in.close();
        fs.close();
    }
}
