
import org.apache.spark.sql.functions._
import org.apache.spark.sql.types._
import org.apache.spark.sql.functions.{col,expr,column}

// Simplest select alternatives
customerDf.select("firstname","lastname")
customerDf.select($"firstname",$"lastname")
customerDf.select('firstname,'lastname)
customerDf.select(col("firstname"),col("lastname"))
customerDf.select(column("firstname"),column("lastname"))
customerDf.selectExpr("firstname","lastname")
customerDf.select(expr("firstname"),expr("lastname"))

// The following does not work expecting expr for individual columns
//customerDf.selectExpr("firstname,lastname")

// Simple select , use of column names
val sel1 = customerDf.select("firstname","lastname","demographics","demographics.credit_rating")
sel1.show

// Complex demo showing combination of the above techniques

val sel2 =customerDf.select($"firstname",'lastname,col("demographics.education_status"),
  column("demographics.credit_rating"),
  customerDf.col("salutation"),
  expr("concat_ws(' ',firstname, lastname) name"))
sel2.show


// Array Explicit select of array elements

arrDf.selectExpr("customer_id", "income_range(0) as lower_bound", "income_range(1) as upper")
arrDf.select($"customer_id", $"income_range"(0), $"income_range"(1))
arrDf.select($"customer_id", $"income_range"(0).as("lower_bound"), $"income_range"(1))
arrDf.select($"customer_id", $"income_range"(0).as("lower_bound"), $"income_range"(1).as("upper_bound"))
arrDf.select($"customer_id", $"income_range"(0).alias("lower_bound"), $"income_range"(1).alias("upper_bound"))
// Array Expode Example

arrDf.selectExpr("customer_id", "explode(income_range)")


// COMMAND ----------

nestedDf.select("customer_id","name.first","name.last").show()
nestedDf.select($"customer_id",$"name.first",$"name.last").show()
nestedDf.select("customer_id","name.*").show()
nestedDf.select($"customer_id",$"name.*").show()
nestedDf.selectExpr("customer_id","name.*").show()

