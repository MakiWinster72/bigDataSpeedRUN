# HBase Java API 实验

> [!note]
> 本实验使用 HBase 2.6 API 完成表查询、数据扫描、列族修改、清空表和行数统计。请先完成 [HBase 安装](./hbaseInstall.md)。

> [!tip]
> 会 Docker 的同学也可以改用 [Docker 快捷方式](./lab3-docker.md) 完成本实验。

## 一、准备源码

Java 源码位于 `docs/lab3/code/`：

- `ListTables.java`
- `ScanTable.java`
- `ModifyColumnFamily.java`
- `TruncateTable.java`
- `CountRows.java`

把源码放到虚拟机的实验目录。可以使用 [VS Code 远程登录](../other/vscodessh.md) 直接在虚拟机中编辑，也可以手动复制：

```bash
mkdir -p ~/lab3/code
# 将 docs/lab3/code/ 下的 *.java 复制到 ~/lab3/code/
```

## 二、编译

进入代码目录并编译：

```bash
cd ~/lab3/code
javac -cp "$(hbase classpath)" *.java
```

`$(hbase classpath)` 会展开为 HBase 的所有依赖 jar，保证编译能通过。

也可以打包成一个 JAR：

```bash
jar -cvf lab3-hbase.jar *.class
hbase org.apache.hadoop.util.RunJar lab3-hbase.jar 类名 参数...
```

或直接运行：

```bash
java -cp ".:$(hbase classpath)" 类名 参数...
```

## 三、准备测试表

```bash
hbase shell <<'EOF'
create 'mytable', 'cf1'
put 'mytable', 'row1', 'cf1:name', 'Alice'
put 'mytable', 'row2', 'cf1:name', 'Bob'
exit
EOF
```

如果表已经存在，可先在 HBase Shell 中删除：

```ruby
disable 'mytable'
drop 'mytable'
```

## 四、列出所有表

```bash
java -cp ".:$(hbase classpath)" ListTables
```

Shell 等价命令：

```ruby
list
```

## 五、扫描表记录

```bash
java -cp ".:$(hbase classpath)" ScanTable mytable
```

Shell 等价命令：

```ruby
scan 'mytable'
```

## 六、添加和删除列族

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

## 七、统计表行数

```bash
java -cp ".:$(hbase classpath)" CountRows mytable
```

Shell 等价命令：

```ruby
count 'mytable'
```

## 八、清空表

```bash
java -cp ".:$(hbase classpath)" TruncateTable mytable
```

程序通过 Admin API 禁用并清空表，同时保留原有 Region 分区。

Shell 等价命令：

```ruby
truncate_preserve 'mytable'
```

## 九、清理编译产物

```bash
cd ~/lab3/code
rm -f *.class lab3-hbase.jar
```
