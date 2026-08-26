import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.client.Result;
import org.apache.hadoop.hbase.client.ResultScanner;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.client.Table;

public class CountRows {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("用法: CountRows <表名>");
            System.exit(1);
        }

        try (Connection connection = ConnectionFactory.createConnection(HBaseConfiguration.create());
             Table table = connection.getTable(TableName.valueOf(args[0]));
             ResultScanner scanner = table.getScanner(new Scan())) {
            long count = 0;
            for (Result ignored : scanner) {
                count++;
            }
            System.out.println("Total rows in table " + args[0] + ": " + count);
        }
    }
}
