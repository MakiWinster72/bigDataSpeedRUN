import java.io.IOException;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * 合并去重任务的 Reducer。
 *
 * 相同 key（即相同内容）的多条记录会被合并到一个分组，
 * 这里只输出一次，即可达到去重目的。
 */
public class MergeReducer extends Reducer<Text, NullWritable, Text, NullWritable> {
    @Override
    protected void reduce(Text key, Iterable<NullWritable> values, Context context)
            throws IOException, InterruptedException {
        // 每个 key 只输出一次，忽略其重复次数
        context.write(key, NullWritable.get());
    }
}
