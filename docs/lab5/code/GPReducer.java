import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class GPReducer extends Reducer<Text, Text, Text, Text> {
    @Override
    protected void reduce(Text key, Iterable<Text> values, Context context)
            throws IOException, InterruptedException {
        List<String> children = new ArrayList<>();
        List<String> parents = new ArrayList<>();

        for (Text value : values) {
            String relation = value.toString();
            if (relation.startsWith("CHILD:")) {
                children.add(relation.substring("CHILD:".length()));
            } else if (relation.startsWith("PARENT:")) {
                parents.add(relation.substring("PARENT:".length()));
            }
        }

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
