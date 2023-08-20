# IO - Schemas

## Common
```scala
import org.apache.spark.sql.functions._
import org.apache.spark.sql.types._
import org.apache.spark.sql._
val productList = List(
  Row("01", "Scroll Mouse", 250, 20),
  Row("02", "Optical Mouse", 350, 20),
  Row("03", "Wireless Mouse", 450, 50),
  Row("04", "Wireless Keyboard", 580, 50),
  Row("05", "Standard Keyboard", 360, 10),
  Row("06", "16 GB Flash Storage", 240
  Row("07", "32 GB Flash Storage", 320, 50),
  Row("08", "64 GB Flash Storage", 430, 25)
)
```
### Create DataFrame from RDD[Row] and StructType 
use of : ``def createDataFrame(rowRDD: RDD[Row], schema: StructType): DataFrame`` 

```scala
// Define schema 
val schema =  StructType(Seq(
  StructField("prod_id", StringType, nullable = false),
  StructField("prod_name", StringType, nullable = false),
  StructField("list_price", IntegerType, nullable = false),
  StructField("qty",IntegerType, nullable = false)
))

// List with data
// Create a dataframe 
//def createDataFrame(rowRDD: RDD[Row], schema: StructType): DataFrame
val products1 = spark.createDataFrame(spark.sparkContext.parallelize(productList), productSchemaStruct)
```
import org.apache.spark.sql.functions._
import org.apache.spark.sql.types._
import org.apache.spark.sql._
val productList = List(
  Row("01", "Scroll Mouse", 250, 20),
  Row("02", "Optical Mouse", 350, 20)
)
    val productDF = spark.createDataFrame(productList).toDF("prod_id", "prod_name", "list_price", "qty")

val arrSchema = StructType(Seq(
  StructField("customer_id", StringType, nullable = false),
  StructField("income_range", ArrayType(DoubleType), nullable = false)
))

val arrRowList = Seq(
  Row("cus1",Seq(10.0,20.0)),
  Row("cus2",Seq(30.0,40.0)),
  Row("cus3",Seq(15.0,35.0))).asJava

val arrDf = spark.createDataFrame(arrRowList,arrSchema)
```
# DDL Schema definition

```scala

// Ad Hoc Simple DataFrame creation examples
List(1,2,3).toDF("key")
// Alternative
val ds = spark.createDataset(List(1,2,3)).toDF("key")

List((1,"a"),(2,"b"),(3,"c")).toDF("key","value")

// Schema definition using StructType
import org.apache.spark.sql._
import org.apache.spark.sql.types._
import scala.collection.JavaConverters._
var schema = StructType(Seq(
  StructField("key",IntegerType),
  StructField("value",StringType),
))

val rowList = Seq(Row(1,"a"),Row(2,"b"),Row(3,"c")).asJava
spark.createDataFrame(rowList,schema)


// Array example

val arrSchema = StructType(Seq(
  StructField("customer_id", StringType, nullable = false),
  StructField("income_range", ArrayType(DoubleType), nullable = false)
))

val arrRowList = Seq(
  Row("cus1",Seq(10.0,20.0)),
  Row("cus2",Seq(30.0,40.0)),
  Row("cus3",Seq(15.0,35.0))).asJava

val arrDf = spark.createDataFrame(arrRowList,arrSchema)


// Nested example

val nameSchema = StructType(Seq(
  StructField("first", StringType, nullable = false),
  StructField("last", StringType, nullable = false)
))
val nestedSchema = StructType(Seq(
  StructField("customer_id", StringType, nullable = false),
  StructField("name", nameSchema, nullable = false)
))

val  nestedRowList = Seq(
  Row("cus1", ("Joe","Doe")),
  Row("cus2", ("John","Smith")),
).asJava

val nestedDf = spark.createDataFrame(nestedRowList,nestedSchema)
```
// customerDf from JSON file
val customerDfSchema_DDL = "address_id INT,birth_country STRING,birthdate date,customer_id INT,demographics STRUCT<buy_potential: STRING, credit_rating: STRING, education_status: STRING, income_range: ARRAY<INT>, purchase_estimate: INT, vehicle_count: INT>,email_address STRING,firstname STRING,gender STRING,is_preffered_customer STRING,lastname STRING,salutation STRING"

val customerDf = spark.read.
format("json").
schema(customerDfSchema_DDL).
load("/data/customer.json")

customerDf.printSchema()

// webSalesDf from CSV file
val webSalesSchema = "ws_sold_date_sk LONG,ws_sold_time_sk LONG,ws_ship_date_sk LONG,ws_item_sk LONG,ws_bill_customer_sk LONG,ws_bill_cdemo_sk LONG,ws_bill_hdemo_sk LONG,ws_bill_addr_sk LONG,ws_ship_customer_sk LONG,ws_ship_cdemo_sk LONG,ws_ship_hdemo_sk LONG,ws_ship_addr_sk LONG,ws_web_page_sk LONG,ws_web_site_sk LONG,ws_ship_mode_sk LONG,ws_warehouse_sk LONG,ws_promo_sk LONG,ws_order_number LONG,ws_quantity INT,ws_wholesale_cost decimal(7,2),ws_list_price decimal(7,2),ws_sales_price decimal(7,2),ws_ext_discount_amt decimal(7,2),ws_ext_sales_price decimal(7,2),ws_ext_wholesale_cost decimal(7,2),ws_ext_list_price decimal(7,2),ws_ext_tax decimal(7,2),ws_coupon_amt decimal(7,2),ws_ext_ship_cost decimal(7,2),ws_net_paid decimal(7,2),ws_net_paid_inc_tax decimal(7,2),ws_net_paid_inc_ship decimal(7,2),ws_net_paid_inc_ship_tax decimal(7,2),ws_net_profit decimal(7,2)"

val csvFileReadOptions = Map("header" -> "true"
,"delimiter" -> ","
,"inferSchema" -> "false")

val webSalesDf = spark.read.
options(csvFileReadOptions).
schema(webSalesSchema).
csv("/data/web_sales.csv")

webSalesDf.printSchema()


// addressDf from parquet file

valaddressDf = spark.read.parquet("/data/address.parquet")

// itemDf from CSV with custom delimiters
val datFileReadOptions = Map("header" -> "true"
,"delimiter" -> "|"
,"inferSchema" -> "false")

val itemSchema = "i_item_sk LONG,i_item_id STRING,i_rec_start_date date,i_rec_end_date date,i_item_desc STRING,i_current_price decimal(7,2),i_wholesale_cost decimal(7,2),i_brand_id INT,i_brand STRING,i_class_id INT,i_class STRING,i_category_id INT,i_category STRING,i_manufact_id INT,i_manufact STRING,i_size STRING,i_formulation STRING,i_color STRING,i_units STRING,i_container STRING,i_manager_id INT,i_product_name STRING"

val itemDf = spark.read.
options(datFileReadOptions).
schema(itemSchema).
csv("/data/item.dat")

itemDf.printSchema


