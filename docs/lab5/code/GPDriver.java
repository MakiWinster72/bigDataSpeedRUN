import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

/**
 * 祖孙关系挖掘任务的驱动器：配置并提交 MapReduce 作业。
 *
 * 用法：GPDriver <输入路径> <输出路径>
 * 输入：每行一条 "child parent" 关系
 * 输出：每行一条 "grandchild grandparent" 关系
 */
public class GPDriver {
    public static void main(String[] args) throws Exception {
        // 校验参数个数
        if (args.length != 2) {
            System.err.println("用法: GPDriver <输入路径> <输出路径>");
            System.exit(1);
        }

        // 创建作业并指定名称
        Job job = Job.getInstance(new Configuration(), "grandchild_grandparent");
        job.setJarByClass(GPDriver.class);  // 指定主类所在的 jar

        // 设置 Mapper 和 Reducer 类
        job.setMapperClass(GPMapper.class);
        job.setReducerClass(GPReducer.class);

        // 设置输出 key/value 类型（本作业中间和最终类型一致）
        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(Text.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(Text.class);

        // 指定输入、输出路径
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        // 提交作业并等待完成；成功返回 0，失败返回 1
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
