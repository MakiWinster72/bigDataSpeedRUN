import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.*;
import java.io.IOException;

public class ListDirHDFS {
    public static void main(String[] args) throws IOException {
        String dirPath = args[0];
        Configuration conf = new Configuration();
        FileSystem fs = FileSystem.get(conf);

        listFiles(fs, new Path(dirPath));
        fs.close();
    }

    private static void listFiles(FileSystem fs, Path dir) throws IOException {
        FileStatus[] files = fs.listStatus(dir);
        for (FileStatus file : files) {
            System.out.println(file.getPath() + " 权限:" + file.getPermission() + " 大小:" + file.getLen());
            if (file.isDirectory()) listFiles(fs, file.getPath());
        }
    }
}
