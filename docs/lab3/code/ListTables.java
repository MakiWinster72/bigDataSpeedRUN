import java.util.List;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.client.Admin;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.client.TableDescriptor;

/**
 * 列出 HBase 中所有的表名。
 *
 * 用法：ListTables
 * 对应 shell 命令：list
 */
public class ListTables {
    public static void main(String[] args) throws Exception {
        // 使用 try-with-resources 自动关闭连接和管理器
        try (Connection connection = ConnectionFactory.createConnection(HBaseConfiguration.create());
             Admin admin = connection.getAdmin()) {
            // 获取所有表的描述符并逐个打印表名
            List<TableDescriptor> tables = admin.listTableDescriptors();
            for (TableDescriptor table : tables) {
                System.out.println("Table Name: " + table.getTableName().getNameAsString());
            }
        }
    }
}
