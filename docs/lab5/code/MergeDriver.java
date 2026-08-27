import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

/**
 * 多文件合并去重任务的驱动器：配置并提交 MapReduce 作业。
 *
 * 用法：MergeDriver <输入路径> <输出路径>
 * 输入：多个文本文件，每行一条记录
 * 输出：去重后的记录（按 key 排序）
 */
public class MergeDriver {
    public static void main(String[] args) throws Exception {
        // 校验参数个数
        if (args.length != 2) {
            System.err.println("用法: MergeDriver <输入路径> <输出路径>");
            System.exit(1);
        }

        // 创建作业并指定名称
        Job job = Job.getInstance(new Configuration(), "merge_dedup");
        job.setJarByClass(MergeDriver.class);

        // 设置 Mapper 和 Reducer 类
        job.setMapperClass(MergeMapper.class);
        job.setReducerClass(MergeReducer.class);

        // 设置输出 key/value 类型
        job.setMapOutputKeyClass(Text.class);
        job.setMapOutputValueClass(NullWritable.class);
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(NullWritable.class);

        // 只用一个 Reducer，保证输出集中在单个 part 文件中
        job.setNumReduceTasks(1);

        // 指定输入、输出路径
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        // 提交作业并等待完成；成功返回 0，失败返回 1
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
