import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.Admin;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;

/**
 * 清空 HBase 表数据（保留表结构和 Region 分区）。
 *
 * 用法：TruncateTable <表名>
 * 对应 shell 命令：truncate_preserve '表名'
 */
public class TruncateTable {
    public static void main(String[] args) throws Exception {
        // 校验参数个数
        if (args.length != 1) {
            System.err.println("用法: TruncateTable <表名>");
            System.exit(1);
        }

        TableName tableName = TableName.valueOf(args[0]);
        try (Connection connection = ConnectionFactory.createConnection(HBaseConfiguration.create());
             Admin admin = connection.getAdmin()) {
            // 表必须已存在
            if (!admin.tableExists(tableName)) {
                throw new IllegalArgumentException("表不存在: " + tableName);
            }
            // 清空前需先禁用表；truncateTable 会保留 Region 分区
            if (admin.isTableEnabled(tableName)) {
                admin.disableTable(tableName);
            }
            admin.truncateTable(tableName, true);
            System.out.println("已清空表: " + tableName);
        }
    }
}
