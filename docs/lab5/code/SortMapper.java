import java.io.IOException;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * 整数排序任务的 Mapper。
 *
 * 每行解析成一个整数，作为 key 输出（value 为 NullWritable）。
 * 使用 IntWritable 而非 Text，可保证按数值大小排序，避免字符串字典序错误。
 */
public class SortMapper extends Mapper<LongWritable, Text, IntWritable, NullWritable> {
    private final IntWritable number = new IntWritable();

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {
        // 读取一行并去除首尾空白
        String line = value.toString().trim();
        if (line.isEmpty()) {
            return;
        }
        try {
            // 解析为整数并输出
            number.set(Integer.parseInt(line));
            context.write(number, NullWritable.get());
        } catch (NumberFormatException exception) {
            // 非整数行直接忽略
            System.err.println("忽略非整数行: " + line);
        }
    }
}
