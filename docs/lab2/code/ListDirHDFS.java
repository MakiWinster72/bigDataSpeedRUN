import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

/**
 * 递归列出 HDFS 目录下的所有文件和子目录及其属性。
 *
 * 用法：ListDirHDFS <HDFS目录>
 * 对应 shell 命令：hdfs dfs -ls -R HDFS目录路径
 */
public class ListDirHDFS {
    public static void main(String[] args) throws IOException {
        // 要递归列出的 HDFS 目录
        String dirPath = args[0];

        // 获取 HDFS 文件系统客户端
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        // 从指定目录开始递归遍历
        listFiles(fs, new Path(dirPath));
        fs.close();
    }

    /**
     * 递归列出目录内容：先打印本层条目，遇到子目录则递归进入。
     */
    private static void listFiles(FileSystem fs, Path dir) throws IOException {
        FileStatus[] files = fs.listStatus(dir);
        for (FileStatus file : files) {
            System.out.println(file.getPath() + " 权限:" + file.getPermission() + " 大小:" + file.getLen());
            if (file.isDirectory()) {
                // 是目录则递归列出其内容
                listFiles(fs, file.getPath());
            }
        }
    }
}
