import java.io.IOException;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * 祖孙关系挖掘的 Mapper。
 *
 * 对每条 "child parent" 记录，以「中间人」为 key 输出两条记录：
 *   1) key=parent, value="CHILD:child"   （parent 是中间人 M，child 是 M 的子）
 *   2) key=child,  value="PARENT:parent" （child 是中间人 M，parent 是 M 的父）
 * 这样 Reducer 就能把某个中间人的所有 children 和 parents 配对。
 */
public class GPMapper extends Mapper<LongWritable, Text, Text, Text> {
    private final Text outKey = new Text();
    private final Text outValue = new Text();

    @Override
    protected void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {
        // 读取一行并去除首尾空白
        String line = value.toString().trim();
        // 跳过空行和表头
        if (line.isEmpty() || line.startsWith("child")) {
            return;
        }

        // 按空白拆分为 child 和 parent 两列
        String[] parts = line.split("\\s+");
        if (parts.length != 2) {
            System.err.println("忽略格式错误的行: " + line);
            return;
        }

        String child = parts[0];
        String parent = parts[1];

        // 以 parent 为中间人，标记其子节点
        outKey.set(parent);
        outValue.set("CHILD:" + child);
        context.write(outKey, outValue);

        // 以 child 为中间人，标记其父节点
        outKey.set(child);
        outValue.set("PARENT:" + parent);
        context.write(outKey, outValue);
    }
}
