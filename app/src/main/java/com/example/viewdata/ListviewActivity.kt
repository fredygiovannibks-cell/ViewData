package id.ac.polbeng.depandienda.viewdata

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.ArrayAdapter
import id.ac.polbeng.depandienda.viewdata.databinding.ActivityListviewBinding
import java.util.Arrays

class ListviewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityListviewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityListviewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengambil data dari string-array di strings.xml
        var dataArray: Array<String> = resources.getStringArray(R.array.jurusan)

        // Mengurutkan data jurusan sesuai abjad A-Z
        Arrays.sort(dataArray)

        // Membuat adapter untuk menampilkan data ke layout ListView bawaan Android
        var adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, dataArray)

        // Memasang adapter ke komponen ListView
        binding.listView.adapter = adapter
    }
}