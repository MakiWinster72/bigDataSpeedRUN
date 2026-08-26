import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

public class DeleteFileHDFS {
    public static void main(String[] args) throws IOException {
        String hdfsFile = args[0];
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);
        Path path = new Path(hdfsFile);
        if (!fs.delete(path, false)) {
            fs.close();
            throw new IOException("文件不存在或删除失败: " + path);
        }
        fs.close();
    }
}
