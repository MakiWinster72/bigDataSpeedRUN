import java.io.IOException;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * 合并去重任务的 Mapper。
 *
 * 把每一行文本作为 key 输出（value 为 NullWritable），
 * 这样相同内容会进入同一个 Reducer 分组，从而实现去重。
 */
public class MergeMapper extends Mapper<LongWritable, Text, Text, NullWritable> {
    private final Text line = new Text();

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {
        // 读取一行并去除首尾空白
        String content = value.toString().trim();
        if (!content.isEmpty()) {
            // 整行作为 key 输出
            line.set(content);
            context.write(line, NullWritable.get());
        }
    }
}
