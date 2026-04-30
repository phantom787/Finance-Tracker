package com.financetracker.utils

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import com.financetracker.data.models.AppTransaction
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

object DataExportHelper {

    fun exportTransactionsToCsv(context: Context, transactions: List<AppTransaction>) {
        val fileName = "FinanceTracker_Export_${SimpleDateFormat("yyyyMMdd_HHmm", Locale.getDefault()).format(Date())}.csv"
        val file = File(context.cacheDir, fileName)
        
        val header = "Date,Amount,Type,Category,Merchant,Description,Source\n"
        val sdf = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())

        try {
            FileOutputStream(file).use { out ->
                out.write(header.toByteArray())
                transactions.forEach { t ->
                    val row = "${sdf.format(Date(t.date))},${t.amount},${t.type},\"${t.category}\",\"${t.merchant}\",\"${t.description}\",${t.source}\n"
                    out.write(row.toByteArray())
                }
            }
            shareFile(context, file)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun shareFile(context: Context, file: File) {
        val uri = FileProvider.getUriForFile(context, "${context.packageName}.provider", file)
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "text/csv"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Export Data"))
    }
}
