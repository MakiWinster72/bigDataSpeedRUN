# HBase Java API 实验

本实验使用 HBase 2.6 API 完成表查询、数据扫描、列族修改、清空表和行数统计。请先完成 [HBase Docker 环境](./hbaseInstall.md)。

Java 源码已经分别保存在 `docs/lab3/code/`：

- `ListTables.java`
- `ScanTable.java`
- `ModifyColumnFamily.java`
- `TruncateTable.java`
- `CountRows.java`

## 一、编译

通过 VS Code 连接 `hbase` 容器，或者执行：

```bash
docker exec -it hbase bash
```

在容器中编译：

```bash
cd /home/hadoop/lab3/code
javac -cp "$(hbase classpath)" *.java
jar -cvf lab3-hbase.jar *.class
```

运行格式：

```bash
hbase org.apache.hadoop.util.RunJar lab3-hbase.jar 类名 参数...
```

也可以直接运行：

```bash
java -cp ".:$(hbase classpath)" 类名 参数...
```

## 二、准备测试表

```bash
hbase shell <<'EOF'
create 'mytable', 'cf1'
put 'mytable', 'row1', 'cf1:name', 'Alice'
put 'mytable', 'row2', 'cf1:name', 'Bob'
exit
EOF
```

如果表已经存在，可先在 HBase Shell 中执行：

```ruby
disable 'mytable'
drop 'mytable'
```

## 三、列出所有表

```bash
java -cp ".:$(hbase classpath)" ListTables
```

Shell 等价命令：

```ruby
list
```

## 四、扫描表记录

```bash
java -cp ".:$(hbase classpath)" ScanTable mytable
```

Shell 等价命令：

```ruby
scan 'mytable'
```

## 五、添加和删除列族

添加列族：

```bash
java -cp ".:$(hbase classpath)" ModifyColumnFamily mytable add newcf
```

删除列族：

```bash
java -cp ".:$(hbase classpath)" ModifyColumnFamily mytable delete newcf
```

Shell 等价命令：

```ruby
alter 'mytable', 'newcf'
alter 'mytable', 'delete' => 'newcf'
```

本示例使用 HBase 2.6 的 `ColumnFamilyDescriptor` API，不再使用旧版的 `HColumnDescriptor`。

## 六、统计表行数

```bash
java -cp ".:$(hbase classpath)" CountRows mytable
```

Shell 等价命令：

```ruby
count 'mytable'
```

## 七、清空表

```bash
java -cp ".:$(hbase classpath)" TruncateTable mytable
```

程序通过 Admin API 禁用并清空表，同时保留原有 Region 分区。

Shell 等价命令：

```ruby
truncate_preserve 'mytable'
```

## 八、清理编译产物

```bash
rm -f /home/hadoop/lab3/code/*.class /home/hadoop/lab3/code/lab3-hbase.jar
```

由于 `docs/lab3/code/` 已挂载到容器，删除操作会同步到宿主机。这里只删除编译产物，不要删除源码文件。
