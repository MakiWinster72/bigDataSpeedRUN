import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

public class GPDriver {
    public static void main(String[] args) throws Exception {
        if (args.length != 2) {
            System.err.println("用法: GPDriver <输入路径> <输出路径>");
            System.exit(1);
        }

        Job job = Job.getInstance(new Configuration(), "grandchild_grandparent");
        job.setJarByClass(GPDriver.class);
        job.setMapperClass(GPMapper.class);
        job.setReducerClass(GPReducer.class);
        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(Text.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(Text.class);
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
