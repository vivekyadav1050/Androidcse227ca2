package com.example.ca2aandroidcse227

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var btnFetch: Button
    private lateinit var progressBar: ProgressBar
    private lateinit var tvNews: TextView

    // Replace with your actual Mediastack API access key
    private val apiKey = "fbc095c0de638cea94cc4eec9e0a3f40"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnFetch = findViewById(R.id.btnFetch)
        progressBar = findViewById(R.id.progressBar)
        tvNews = findViewById(R.id.tvNews)

        btnFetch.setOnClickListener {
            fetchNews()
        }
    }

    private fun fetchNews() {
        progressBar.visibility = View.VISIBLE
        btnFetch.isEnabled = false
        tvNews.text = "Loading..."

        RetrofitClient.apiService.getNews(accessKey = apiKey, limit = 10)
            .enqueue(object : Callback<NewsResponse> {
                override fun onResponse(call: Call<NewsResponse>, response: Response<NewsResponse>) {
                    progressBar.visibility = View.GONE
                    btnFetch.isEnabled = true

                    val body = response.body()
                    if (body != null && body.data != null) {
                        val titles = body.data.joinToString("\n\n") { it.title ?: "No Title" }
                        tvNews.text = titles
                    } else {
                        tvNews.text = "Error"
                    }
                }

                override fun onFailure(call: Call<NewsResponse>, t: Throwable) {
                    progressBar.visibility = View.GONE
                    btnFetch.isEnabled = true
                    tvNews.text = "Error"
                }
            })
    }
}
