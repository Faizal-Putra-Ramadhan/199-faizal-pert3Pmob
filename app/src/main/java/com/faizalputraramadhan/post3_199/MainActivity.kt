package com.faizalputraramadhan.post3_199

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.faizalputraramadhan.post3_199.ResultActivity.Companion.DATA_JK
import com.faizalputraramadhan.post3_199.ResultActivity.Companion.DATA_NAMA
import com.faizalputraramadhan.post3_199.ResultActivity.Companion.DATA_UMUR
import com.faizalputraramadhan.post3_199.ResultActivity.Companion.DATA_USERNAME
import com.faizalputraramadhan.post3_199.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        binding.apply {
            tombolsubmit.setOnClickListener {
                val name = isinama.text.toString()
                val username = isiusername.text.toString()
                val umur = isiumur.text.toString()

                if (isipassword.text.toString() != isiconfirm.text.toString()){
                    Toast.makeText(this@MainActivity,"Password Does Not Match!!!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val intent = Intent(this@MainActivity, ResultActivity::class.java)
                intent.putExtra(DATA_NAMA, name)
                intent.putExtra(DATA_USERNAME, username)
                intent.putExtra(DATA_UMUR, umur)

                if (rdb1.isChecked){
                    intent.putExtra(DATA_JK, rdb1.text.toString())
                }else if(rdb2.isChecked){
                    intent.putExtra(DATA_JK, rdb2.text.toString())
                }
                startActivity(intent)
            }
        }

    }
}