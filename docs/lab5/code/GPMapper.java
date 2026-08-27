import java.io.IOException;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class GPMapper extends Mapper<LongWritable, Text, Text, Text> {
    private final Text outKey = new Text();
    private final Text outValue = new Text();

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {
        String line = value.toString().trim();
        if (line.isEmpty() || line.startsWith("child")) {
            return;
        }

        String[] parts = line.split("\\s+");
        if (parts.length != 2) {
            System.err.println("忽略格式错误的行: " + line);
            return;
        }

        String child = parts[0];
        String parent = parts[1];
        outKey.set(parent);
        outValue.set("CHILD:" + child);
        context.write(outKey, outValue);
        outKey.set(child);
        outValue.set("PARENT:" + parent);
        context.write(outKey, outValue);
    }
}
