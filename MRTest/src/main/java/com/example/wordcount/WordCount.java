package com.example.wordcount;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.Mapper;
import org.apache.hadoop.mapreduce.Reducer;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

/**
 * WordCount MapReduce 示例程序
 *
 * 用法:
 * 1. 本地模式 (IDE 运行): WordCount <input_path> <output_path>
 * 2. HDFS 模式: hadoop jar wordcount.jar com.example.wordcount.WordCount
 * <hdfs_input> <hdfs_output>
 */
public class WordCount {

    /**
     * Mapper 类
     * 输入: <行偏移量, 行内容>
     * 输出: <单词, 1>
     */
    public static class TokenizerMapper extends Mapper<Object, Text, Text, IntWritable> {

        private final static IntWritable one = new IntWritable(1);
        private Text word = new Text();

        @Override
        public void map(Object key, Text value, Context context) throws IOException, InterruptedException {
            // 将每行文本分割成单词
            StringTokenizer itr = new StringTokenizer(value.toString());
            while (itr.hasMoreTokens()) {
                // 转换为小写并去除标点符号
                String token = itr.nextToken().toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
                if (!token.isEmpty()) {
                    word.set(token);
                    context.write(word, one);
                }
            }
        }
    }

    /**
     * Reducer 类
     * 输入: <单词, [1, 1, 1, ...]>
     * 输出: <单词, 总计数>
     */
    public static class IntSumReducer extends Reducer<Text, IntWritable, Text, IntWritable> {

        private IntWritable result = new IntWritable();

        @Override
        public void reduce(Text key, Iterable<IntWritable> values, Context context)
                throws IOException, InterruptedException {
            int sum = 0;
            for (IntWritable val : values) {
                sum += val.get();
            }
            result.set(sum);
            context.write(key, result);
        }
    }

    /**
     * 主函数 - 配置和运行 MapReduce 作业
     */
    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("用法: WordCount <input_path> <output_path>");
            System.err.println("示例: WordCount input output");
            System.exit(1);
        }

        // 创建配置
        Configuration conf = new Configuration();

        // 使用 FileOutputCommitter v1 算法（解决 macOS 外置磁盘的元数据文件问题）
        conf.set("mapreduce.fileoutputcommitter.algorithm.version", "1");

        // 设置本地临时目录到用户主目录，避免外置磁盘元数据文件问题
        String homeDir = System.getProperty("user.home");
        conf.set("hadoop.tmp.dir", homeDir + "/.hadoop/tmp");

        // 忽略隐藏文件（如macOS的._*文件）
        conf.setBoolean("mapreduce.input.fileinputformat.input.dir.recursive", true);

        // 本地模式运行时，不需要连接 HDFS
        // 如果要连接 HDFS，取消下面注释:
        // conf.set("fs.defaultFS", "hdfs://localhost:9000");

        // 创建作业
        Job job = Job.getInstance(conf, "Word Count");
        job.setJarByClass(WordCount.class);

        // 设置 Mapper 和 Reducer
        job.setMapperClass(TokenizerMapper.class);
        job.setCombinerClass(IntSumReducer.class); // Combiner 用于本地聚合，减少网络传输
        job.setReducerClass(IntSumReducer.class);

        // 设置输出键值类型
        job.setOutputKeyClass(Text.class);
        job.setOutputValueClass(IntWritable.class);

        // 设置输入输出路径
        FileInputFormat.addInputPath(job, new Path(args[0]));
        FileOutputFormat.setOutputPath(job, new Path(args[1]));

        // 运行作业并等待完成
        System.exit(job.waitForCompletion(true) ? 0 : 1);
    }
}
