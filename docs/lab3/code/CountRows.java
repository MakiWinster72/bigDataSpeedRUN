import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.client.Result;
import org.apache.hadoop.hbase.client.ResultScanner;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.client.Table;

/**
 * 统计 HBase 表的总行数。
 *
 * 用法：CountRows <表名>
 * 对应 shell 命令：count '表名'
 */
public class CountRows {
    public static void main(String[] args) throws Exception {
        // 校验参数个数
        if (args.length != 1) {
            System.err.println("用法: CountRows <表名>");
            System.exit(1);
        }

        // 使用 try-with-resources 自动关闭连接、表和扫描器
        try (Connection connection = ConnectionFactory.createConnection(HBaseConfiguration.create());
             Table table = connection.getTable(TableName.valueOf(args[0]));
             ResultScanner scanner = table.getScanner(new Scan())) {
            long count = 0;
            // 逐行遍历，统计行数
            for (Result ignored : scanner) {
                count++;
            }
            System.out.println("Total rows in table " + args[0] + ": " + count);
        }
    }
}
