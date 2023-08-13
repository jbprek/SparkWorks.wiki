
// COMMAND ----------

val customerPurchases = webSalesDf.selectExpr("ws_bill_customer_sk customer_id","ws_item_sk item_id")

// COMMAND ----------

customerPurchases.show

// COMMAND ----------

customerPurchases.groupBy("customer_id").agg(count("item_id").alias("item_count")).show

// COMMAND ----------

customerDf.select(year($"birthdate")).show

// COMMAND ----------

webSalesDf.agg(
  max("ws_sales_price"),
  min("ws_sales_price"),
  avg("ws_sales_price"),
  mean("ws_sales_price"),
  count("ws_sales_price")
)
  .show

// COMMAND ----------

webSalesDf.count

// COMMAND ----------

webSalesDf.select(count("*")).show

// COMMAND ----------

webSalesDf.select(count("ws_sales_price")).show

// COMMAND ----------

display(webSalesDf.describe("ws_sales_price"))

// COMMAND ----------

display(webSalesDf.summary("stddev"))

// COMMAND ----------

display(customerDf.groupBy(
  customerDf("birth_country"), $"birthdate")
  .agg(count("*").as("count"))
  .sort(desc("count")))
