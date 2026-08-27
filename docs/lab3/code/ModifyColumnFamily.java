import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.Admin;
import org.apache.hadoop.hbase.client.ColumnFamilyDescriptorBuilder;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.util.Bytes;

/**
 * 为 HBase 表添加或删除列族。
 *
 * 用法：ModifyColumnFamily <表名> <add|delete> <列族名>
 * 对应 shell 命令：alter '表名', '列族名' / alter '表名', 'delete' => '列族名'
 */
public class ModifyColumnFamily {
    public static void main(String[] args) throws Exception {
        // 校验参数个数
        if (args.length != 3) {
            System.err.println("用法: ModifyColumnFamily <表名> <add|delete> <列族名>");
            System.exit(1);
        }

        // 解析命令行参数
        TableName tableName = TableName.valueOf(args[0]);
        String operation = args[1];  // add 或 delete
        String family = args[2];     // 列族名

        try (Connection connection = ConnectionFactory.createConnection(HBaseConfiguration.create());
             Admin admin = connection.getAdmin()) {
            // 表必须已存在
            if (!admin.tableExists(tableName)) {
                throw new IllegalArgumentException("表不存在: " + tableName);
            }

            if ("add".equalsIgnoreCase(operation)) {
                // 添加列族：使用 ColumnFamilyDescriptorBuilder 构建列族描述
                admin.addColumnFamily(tableName, ColumnFamilyDescriptorBuilder.of(family));
                System.out.println("已添加列族: " + family);
            } else if ("delete".equalsIgnoreCase(operation)) {
                // 删除列族：列族名需转为字节数组
                admin.deleteColumnFamily(tableName, Bytes.toBytes(family));
                System.out.println("已删除列族: " + family);
            } else {
                throw new IllegalArgumentException("操作必须是 add 或 delete");
            }
        }
    }
}
