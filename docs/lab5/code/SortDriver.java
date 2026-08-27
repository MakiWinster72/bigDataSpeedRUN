import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

/**
 * 整数排序任务的驱动器：配置并提交 MapReduce 作业。
 *
 * 用法：SortDriver <输入路径> <输出路径>
 * 输入：多个文件，每行一个整数
 * 输出：每行 "rank value"，rank 从 1 开始的升序序号
 */
public class SortDriver {
    public static void main(String[] args) throws Exception {
        // 校验参数个数
        if (args.length != 2) {
            System.err.println("用法: SortDriver <输入路径> <输出路径>");
            System.exit(1);
        }

        // 创建作业并指定名称
        Job job = Job.getInstance(new Configuration(), "sort_rank");
        job.setJarByClass(SortDriver.class);

        // 设置 Mapper 和 Reducer 类
        job.setMapperClass(SortMapper.class);
        job.setReducerClass(SortReducer.class);

        // 设置输出 key/value 类型
        job.setMapOutputKeyClass(IntWritable.class);
        job.setMapOutputValueClass(NullWritable.class);
        job.setOutputKeyClass(IntWritable.class);
        job.setOutputValueClass(IntWritable.class);

        // 只用一个 Reducer，保证全局有序和连续序号
        job.setNumReduceTasks(1);

        // 指定输入、输出路径
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        // 提交作业并等待完成；成功返回 0，失败返回 1
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
