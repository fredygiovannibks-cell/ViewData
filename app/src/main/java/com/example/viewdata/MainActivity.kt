package id.ac.polbeng.depandienda.viewdata

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import id.ac.polbeng.depandienda.viewdata.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Aksi ketika tombol Tampilkan Daftar Jurusan diklik
        binding.btnViewList.setOnClickListener {
            startActivity(Intent(applicationContext, ListviewActivity::class.java))
        }
    }
}