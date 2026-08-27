# MapReduce Java 实验

本实验使用 Java MapReduce 完成数据合并去重、整数排序及祖孙关系挖掘。独立源码位于 `docs/lab5/code/`。

## 实验环境

- Hadoop 3.5.0；
- HDFS；
- YARN；
- OpenJDK 17；
- `javac` 和 `jar`。

可以使用现有 Hadoop Docker 集群完成实验，参见：[Docker](./lab5-docker.md)。

## 一、编译和打包

进入源码目录：

```bash
cd /home/hadoop/lab5/code
```

编译全部 Java 文件并生成一个 JAR：

```bash
rm -rf build
mkdir build
javac -cp "$(hadoop classpath)" -d build *.java
jar -cvf lab5-mapreduce.jar -C build .
```

运行格式：

```bash
hadoop jar lab5-mapreduce.jar 主类 HDFS输入路径 HDFS输出路径
```

> [!warning]
> MapReduce 要求输出目录不存在。重复运行作业前，必须先删除原输出目录。

## 二、合并文件并去重

使用以下三个类：

- `MergeMapper.java`
- `MergeReducer.java`
- `MergeDriver.java`

准备本地输入文件：

```bash
mkdir -p /tmp/lab5/merge

cat > /tmp/lab5/merge/fileA.txt <<'EOF'
20150101 x
20150102 y
20150103 x
20150104 y
20150105 z
20150106 x
EOF

cat > /tmp/lab5/merge/fileB.txt <<'EOF'
20150101 y
20150102 y
20150103 x
20150104 z
20150105 y
EOF
```

上传到 HDFS：

```bash
hdfs dfs -rm -r -f /lab5/merge_input /lab5/merge_output
hdfs dfs -mkdir -p /lab5/merge_input
hdfs dfs -put /tmp/lab5/merge/*.txt /lab5/merge_input/
```

提交作业：

```bash
hadoop jar lab5-mapreduce.jar MergeDriver \
  /lab5/merge_input \
  /lab5/merge_output
```

查看结果：

```bash
hdfs dfs -cat /lab5/merge_output/part-*
```

Mapper 将整行作为 key，Reducer 对每个 key 只输出一次，因此结果会去重并按文本 key 排序。

## 三、多文件整数排序并输出序号

使用以下三个类：

- `SortMapper.java`
- `SortReducer.java`
- `SortDriver.java`

准备本地数据：

```bash
mkdir -p /tmp/lab5/sort

printf '33\n37\n12\n40\n' > /tmp/lab5/sort/one.txt
printf '4\n16\n39\n5\n' > /tmp/lab5/sort/two.txt
printf '1\n45\n25\n' > /tmp/lab5/sort/three.txt
```

上传到 HDFS：

```bash
hdfs dfs -rm -r -f /lab5/sort_input /lab5/sort_output
hdfs dfs -mkdir -p /lab5/sort_input
hdfs dfs -put /tmp/lab5/sort/*.txt /lab5/sort_input/
```

提交作业：

```bash
hadoop jar lab5-mapreduce.jar SortDriver \
  /lab5/sort_input \
  /lab5/sort_output
```

查看结果：

```bash
hdfs dfs -cat /lab5/sort_output/part-*
```

`SortMapper` 使用 `IntWritable` 作为 key，避免字符串字典序导致 `12` 排在 `4` 前面。`SortDriver` 使用一个 Reducer，以保证全局升序及连续序号。

## 四、挖掘祖孙关系

使用以下三个类：

- `GPMapper.java`
- `GPReducer.java`
- `GPDriver.java`

准备关系数据：

```bash
mkdir -p /tmp/lab5/gp

cat > /tmp/lab5/gp/child-parent.txt <<'EOF'
Steven Lucy
Steven Jack
Jone Lucy
Jone Jack
Lucy Mary
Lucy Frank
Jack Alice
Jack Jesse
David Alice
David Jesse
Philip David
Philip Alma
Mark David
Mark Alma
EOF
```

上传到 HDFS：

```bash
hdfs dfs -rm -r -f /lab5/gp_input /lab5/gp_output
hdfs dfs -mkdir -p /lab5/gp_input
hdfs dfs -put /tmp/lab5/gp/child-parent.txt /lab5/gp_input/
```

提交作业：

```bash
hadoop jar lab5-mapreduce.jar GPDriver \
  /lab5/gp_input \
  /lab5/gp_output
```

查看结果：

```bash
hdfs dfs -cat /lab5/gp_output/part-*
```

Mapper 为每条 `child parent` 关系生成两条以中间人为 key 的记录。Reducer 将中间人的 children 和 parents 做笛卡尔组合，输出 `grandchild grandparent`。

旧教程中的运行命令错误地使用了不存在的 `org.example.GPDriver`。当前源码没有声明 package，正确主类名是 `GPDriver`。

## 五、清理实验数据

```bash
hdfs dfs -rm -r -f \
  /lab5/merge_input /lab5/merge_output \
  /lab5/sort_input /lab5/sort_output \
  /lab5/gp_input /lab5/gp_output

rm -rf /tmp/lab5
cd /home/hadoop/lab5/code
rm -rf build lab5-mapreduce.jar
```
