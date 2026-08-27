import java.io.IOException;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class MergeMapper extends Mapper<LongWritable, Text, Text, NullWritable> {
    private final Text line = new Text();

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {
        String content = value.toString().trim();
        if (!content.isEmpty()) {
            line.set(content);
            context.write(line, NullWritable.get());
        }
    }
}
