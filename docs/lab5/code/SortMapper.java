import java.io.IOException;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class SortMapper extends Mapper<LongWritable, Text, IntWritable, NullWritable> {
    private final IntWritable number = new IntWritable();

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {
        String line = value.toString().trim();
        if (line.isEmpty()) {
            return;
        }
        try {
            number.set(Integer.parseInt(line));
            context.write(number, NullWritable.get());
        } catch (NumberFormatException exception) {
            System.err.println("忽略非整数行: " + line);
        }
    }
}
