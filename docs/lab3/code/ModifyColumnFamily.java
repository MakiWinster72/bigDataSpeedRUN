import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.Admin;
import org.apache.hadoop.hbase.client.ColumnFamilyDescriptorBuilder;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.util.Bytes;

public class ModifyColumnFamily {
    public static void main(String[] args) throws Exception {
        if (args.length != 3) {
            System.err.println("用法: ModifyColumnFamily <表名> <add|delete> <列族名>");
            System.exit(1);
        }

        TableName tableName = TableName.valueOf(args[0]);
        String operation = args[1];
        String family = args[2];

        try (Connection connection = ConnectionFactory.createConnection(HBaseConfiguration.create());
             Admin admin = connection.getAdmin()) {
            if (!admin.tableExists(tableName)) {
                throw new IllegalArgumentException("表不存在: " + tableName);
            }

            if ("add".equalsIgnoreCase(operation)) {
                admin.addColumnFamily(tableName, ColumnFamilyDescriptorBuilder.of(family));
                System.out.println("已添加列族: " + family);
            } else if ("delete".equalsIgnoreCase(operation)) {
                admin.deleteColumnFamily(tableName, Bytes.toBytes(family));
                System.out.println("已删除列族: " + family);
            } else {
                throw new IllegalArgumentException("操作必须是 add 或 delete");
            }
        }
    }
}
