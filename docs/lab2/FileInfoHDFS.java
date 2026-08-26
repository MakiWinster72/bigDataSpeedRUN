import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

public class FileInfoHDFS {
    public static void main(String[] args) throws IOException {
        String hdfsFile = args[0];
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        FileStatus status = fs.getFileStatus(new Path(hdfsFile));
        System.out.println("权限: " + status.getPermission());
        System.out.println("大小: " + status.getLen());
        System.out.println("修改时间: " + status.getModificationTime());
        System.out.println("路径: " + status.getPath());

        fs.close();
    }
}
