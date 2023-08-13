val nDF = customerDf.selectExpr("salutation","firstname","lastname","email_address","year(birthdate) birthyear ")
nDF.show

// COMMAND ----------

nDF.count

// COMMAND ----------

nDF.where($"salutation".isNotNull).count

// COMMAND ----------

nDF.where($"salutation" === null).count

// COMMAND ----------

nDF.where($"salutation".isNull).count

// COMMAND ----------

display(nDF.where($"salutation".isNull))

// COMMAND ----------

nDF.na.drop(how="all").count

// COMMAND ----------

display(nDF.na.drop(how="all"))

// COMMAND ----------

display(nDF.na.drop("any"))
display(nDF.na.drop)

// COMMAND ----------

display(nDF.na.drop("any",Seq("firstname","lastname")))

// COMMAND ----------

display(nDF.na.fill(1234))

// COMMAND ----------

display(nDF.na.fill(Map("salutation" -> "UNKNOW","firstname" -> "John", "lastname" -> "Doe", "birthyear" -> 9999)))

// COMMAND ----------

display(customerDf
  .na.drop("any")
  .sort($"firstname",$"lastname".desc)
  .select("firstname","lastname","birthdate"))