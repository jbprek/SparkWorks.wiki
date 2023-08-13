
val arrRowList = Seq(
  Row("cus1",Seq(10.0,20.0)),
  Row("cus2",Seq(30.0,40.0)),
  Row("cus3",Seq(15.0,35.0))).asJava

val df = spark.createDataFrame(List(1,2,3),StructType(StructField("key",IntegerType)))
val df = spark.createDataFrame(List(1,2,3),StructType(Seq(StructField("key",IntegerType))))


val ds = spark.createDataset(List(1,2,3))