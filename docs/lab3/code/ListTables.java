import java.util.List;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.client.Admin;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.client.TableDescriptor;

public class ListTables {
    public static void main(String[] args) throws Exception {
        try (Connection connection = ConnectionFactory.createConnection(HBaseConfiguration.create());
             Admin admin = connection.getAdmin()) {
            List<TableDescriptor> tables = admin.listTableDescriptors();
            for (TableDescriptor table : tables) {
                System.out.println("Table Name: " + table.getTableName().getNameAsString());
            }
        }
    }
}
