import java.io.IOException;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * 整数排序任务的 Reducer。
 *
 * 由于 SortDriver 只用一个 Reducer，key 到达时已按数值升序排好。
 * 这里为每个 key 分配从 1 开始递增的序号，输出 "rank value"。
 */
public class SortReducer extends Reducer<IntWritable, NullWritable, IntWritable, IntWritable> {
    private final IntWritable rank = new IntWritable();  // 复用对象，避免频繁创建
    private int currentRank = 1;                          // 当前序号，从 1 开始

    @Override
    protected void reduce(IntWritable key, Iterable<NullWritable> values, Context context)
            throws IOException, InterruptedException {
        // 每个 key 至少出现一次，每出现一次分配一个连续序号
        for (NullWritable ignored : values) {
            rank.set(currentRank++);
            context.write(rank, key);
        }
    }
}
