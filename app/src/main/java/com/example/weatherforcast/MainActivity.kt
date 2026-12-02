package com.example.weatherforcast

import android.os.AsyncTask
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.RelativeLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.json.JSONObject
import java.net.URL
import java.net.URLEncoder

class MainActivity : AppCompatActivity() {

    var api : String  = "22686a9cf2627b747a0f6495fe2c971b"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        weatherTask("Jaipur").execute()
        findViewById<Button>(R.id.btnChangeCity).setOnClickListener {
            val input = findViewById<EditText>(R.id.editTextCity)
            val requestedCity = input.text.toString().trim()
            if (requestedCity.isEmpty()) {
                input.error = "Enter a city name"
                return@setOnClickListener
            }
            weatherTask(requestedCity).execute()
        }
    }

    inner class weatherTask(private val requestedCity: String) : AsyncTask<String, Void, String>() {
        override fun onPreExecute() {
            super.onPreExecute()
            findViewById<Button>(R.id.btnChangeCity).isEnabled = false
            findViewById<TextView>(R.id.errorText).visibility = View.GONE
            findViewById<RelativeLayout>(R.id.holder).visibility = View.GONE
            findViewById<ProgressBar>(R.id.progressBar).visibility = View.VISIBLE

        }

        override fun doInBackground(vararg params: String?): String? {
            var response : String?

            try {
                val query = URLEncoder.encode(requestedCity, Charsets.UTF_8.name())
                response = URL("https://api.openweathermap.org/data/2.5/weather?q=$query&units=metric&appid=$api")
                    .readText(Charsets.UTF_8)
            }

            catch(e : Exception){
                response = null
            }

            return response
        }


        override fun onPostExecute(result: String?) {
            super.onPostExecute(result)

            try {
                val jsonObject = JSONObject(result)
                val main = jsonObject.getJSONObject("main")
                val wind = jsonObject.getJSONObject("wind")
                val weather = jsonObject.getJSONArray("weather").getJSONObject(0)
                val temp = main.getString("temp") + "° C"
                val humidity = main.getString("humidity") + "%"
                val windSpeed = wind.getString("speed") + "Km/hr"
                val mainMain = weather.getString("main")
                val icon = weather.getString("icon")

                findViewById<TextView>(R.id.city).text = requestedCity
                findViewById<TextView>(R.id.temperature).text = temp
                findViewById<TextView>(R.id.humidity).text = humidity
                findViewById<TextView>(R.id.wind).text = windSpeed
                findViewById<TextView>(R.id.textCondition).text = mainMain

                when(icon) {
                    "01d" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.hot)
                    "01n" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.moon)
                    "02d" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.sun_cloud)
                    "02n" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.cloudy_moon)
                    "03d" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.partly_cloudy)
                    "03n" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.partly_cloudy)
                    "04d" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.partly_cloudy)
                    "04n" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.partly_cloudy)
                    "09d" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.rainy)
                    "09n" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.rainy)
                    "10d" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.rainy)
                    "10n" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.rainy)
                    "11d" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.storm)
                    "11n" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.storm)
                    "13d" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.snow)
                    "13n" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.snow)
                    "50d" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.mist)
                    "50n" -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.mist)
                    else -> findViewById<ImageView>(R.id.img_condition).setImageResource(R.drawable.hot)
                }


                    findViewById<ProgressBar>(R.id.progressBar).visibility = View.GONE
                    findViewById<RelativeLayout>(R.id.holder).visibility = View.VISIBLE

                }


            catch (e : Exception){
                findViewById<ProgressBar>(R.id.progressBar).visibility = View.GONE
                findViewById<TextView>(R.id.errorText).visibility = View.VISIBLE
                findViewById<RelativeLayout>(R.id.holder).visibility = View.GONE
            } finally {
                findViewById<Button>(R.id.btnChangeCity).isEnabled = true
            }
        }

    }
}
