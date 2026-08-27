import java.io.IOException;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.mapreduce.Reducer;

public class SortReducer extends Reducer<IntWritable, NullWritable, IntWritable, IntWritable> {
    private final IntWritable rank = new IntWritable();
    private int currentRank = 1;

    @Override
    protected void reduce(IntWritable key, Iterable<NullWritable> values, Context context)
            throws IOException, InterruptedException {
        for (NullWritable ignored : values) {
            rank.set(currentRank++);
            context.write(rank, key);
        }
    }
}
