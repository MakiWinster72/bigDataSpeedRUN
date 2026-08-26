import org.apache.hadoop.hbase.Cell;
import org.apache.hadoop.hbase.CellUtil;
import org.apache.hadoop.hbase.HBaseConfiguration;
import org.apache.hadoop.hbase.TableName;
import org.apache.hadoop.hbase.client.Connection;
import org.apache.hadoop.hbase.client.ConnectionFactory;
import org.apache.hadoop.hbase.client.Result;
import org.apache.hadoop.hbase.client.ResultScanner;
import org.apache.hadoop.hbase.client.Scan;
import org.apache.hadoop.hbase.client.Table;
import org.apache.hadoop.hbase.util.Bytes;

public class ScanTable {
    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("用法: ScanTable <表名>");
            System.exit(1);
        }

        try (Connection connection = ConnectionFactory.createConnection(HBaseConfiguration.create());
             Table table = connection.getTable(TableName.valueOf(args[0]));
             ResultScanner scanner = table.getScanner(new Scan())) {
            for (Result result : scanner) {
                for (Cell cell : result.rawCells()) {
                    System.out.printf(
                        "Row: %s, Column: %s:%s, Value: %s%n",
                        Bytes.toString(CellUtil.cloneRow(cell)),
                        Bytes.toString(CellUtil.cloneFamily(cell)),
                        Bytes.toString(CellUtil.cloneQualifier(cell)),
                        Bytes.toString(CellUtil.cloneValue(cell))
                    );
                }
            }
        }
    }
}
