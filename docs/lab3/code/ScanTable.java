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

/**
 * 扫描并打印 HBase 表中的所有记录。
 *
 * 用法：ScanTable <表名>
 * 对应 shell 命令：scan '表名'
 */
public class ScanTable {
    public static void main(String[] args) throws Exception {
        // 校验参数个数
        if (args.length != 1) {
            System.err.println("用法: ScanTable <表名>");
            System.exit(1);
        }

        // 使用 try-with-resources 自动关闭连接、表和扫描器
        try (Connection connection = ConnectionFactory.createConnection(HBaseConfiguration.create());
             Table table = connection.getTable(TableName.valueOf(args[0]));
             ResultScanner scanner = table.getScanner(new Scan())) {
            // 遍历每一行，再遍历行内的每个单元格
            for (Result result : scanner) {
                for (Cell cell : result.rawCells()) {
                    // HBase 中行键、列族、限定符、值均为字节，需用 Bytes.toString 转换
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
