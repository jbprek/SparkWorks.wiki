
import org.apache.spark.sql.functions._
import org.apache.spark.sql.types._


import org.apache.spark.sql.functions.{col,expr,column}


// See columns of a DataFrame

customerDf.columns

// RENAME COLUMNS

// Rename a olumn

customerDf.withColumnRenamed($"email_address","mail")

// CHANGE DATATYPE

import org.apache.spark.sql.types._

// COMMAND ----------

customerDf.select($"address_id".cast("long"),$"birthdate".cast(StringType))

// COMMAND ----------

customerDf.selectExpr("cast(address_id as string)","cast(demographics.income_range[0] as double) lowerBound")

// COMMAND ----------

display(customerDf.select("address_id","demographics.income_range"))

// COMMAND ----------

customerDf.columns.size

// COMMAND ----------

import org.apache.spark.sql.functions._

// COMMAND ----------

customerDf.withColumn("fullname",expr("address_id + 1"))

// COMMAND ----------

customerDf.columns

// COMMAND ----------

customerDf.drop("address_id","birth_country","lkajkdjf").columns

// COMMAND ----------

customerDf.drop($"lastname",$"firstname").columns

// COMMAND ----------

val salesStatDf = webSalesDf.select(
  "ws_order_number",
  "ws_item_sk",
  "ws_quantity",
  "ws_net_paid",
  "ws_net_profit",
  "ws_wholesale_cost"
)

// COMMAND ----------

val salesPerfDf = salesStatDf
  .withColumn("expected_net_paid", $"ws_quantity" * $"ws_wholesale_cost")
  .withColumn("calculated_profit", $"ws_net_paid" - $"expected_net_paid")
  .withColumn("unit_price",expr("ws_wholesale_cost / ws_quantity"))
  .withColumn("rounded_unitPrice",round($"unit_price",2))
  .withColumn("brounded_unitPrice",bround($"unit_price",3))

// COMMAND ----------

display(salesPerfDf)

// COMMAND ----------

val Df = customerDf
  .withColumnRenamed("email_address","mail")
  .withColumn("developer_site",lit("insightahead.com"))
  .drop("birth_country","address_id")
  .filter(dayofmonth($"birthdate") < 20)
