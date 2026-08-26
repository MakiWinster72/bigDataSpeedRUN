import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.Admin;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;

public class TruncateTable {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("用法: TruncateTable <表名>");
            System.exit(1);
        }

        TableName tableName = TableName.valueOf(args[0]);
        try (Connection connection = ConnectionFactory.createConnection(HBaseConfiguration.create());
             Admin admin = connection.getAdmin()) {
            if (!admin.tableExists(tableName)) {
                throw new IllegalArgumentException("表不存在: " + tableName);
            }
            if (admin.isTableEnabled(tableName)) {
                admin.disableTable(tableName);
            }
            admin.truncateTable(tableName, true);
            System.out.println("已清空表: " + tableName);
        }
    }
}
