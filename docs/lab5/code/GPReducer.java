import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * 祖孙关系挖掘的 Reducer。
 *
 * 输入按 key（中间人 M）分组，value 集合中混合了 "CHILD:xxx" 和 "PARENT:xxx"。
 * 把 M 的所有 children 与所有 parents 做笛卡尔组合，输出 (grandchild, grandparent)。
 */
public class GPReducer extends Reducer<Text, Text, Text, Text> {
    @Override
    protected void reduce(Text key, Iterable<Text> values, Context context)
            throws IOException, InterruptedException {
        List<String> children = new ArrayList<>();  // 中间人的所有子节点
        List<String> parents = new ArrayList<>();   // 中间人的所有父节点

        // 按前缀区分 CHILD 和 PARENT，分别收集
        for (Text value : values) {
            String relation = value.toString();
            if (relation.startsWith("CHILD:")) {
                children.add(relation.substring("CHILD:".length()));
            } else if (relation.startsWith("PARENT:")) {
                parents.add(relation.substring("PARENT:".length()));
            }
        }

        // 笛卡尔组合：每个 (child, parent) 都是一对祖孙关系
        Text grandchild = new Text();
        Text grandparent = new Text();
        for (String child : children) {
            for (String parent : parents) {
                grandchild.set(child);
                grandparent.set(parent);
                context.write(grandchild, grandparent);
            }
        }
    }
}
