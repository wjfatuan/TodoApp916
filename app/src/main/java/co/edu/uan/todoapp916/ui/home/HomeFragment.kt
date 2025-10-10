package co.edu.uan.todoapp916.ui.home

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.findNavController
import androidx.navigation.fragment.findNavController
import co.edu.uan.todoapp916.R
import co.edu.uan.todoapp916.databinding.FragmentHomeBinding
import java.io.File
import java.io.PrintStream
import java.util.Scanner

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    val tasks = mutableListOf<String>("Task 1", "Task 2", "Task 3")

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, tasks)
        binding.lvTasks.adapter = adapter

        val navController = findNavController()

        readTasksFromFile()

        binding.lvTasks.setOnItemClickListener { parent, view, position, id ->
            val bundle = Bundle()
            bundle.putBoolean("param1", false)
//            navController.navigate(R.id.action_navigation_home_to_navigation_notifications)
            writeDataToFile()
        }

        binding.btnRefresh.setOnClickListener {
            readDataFromFile()
            adapter.notifyDataSetChanged()
        }

        return root
    }

    fun readTasksFromFile() {
        val input = requireContext().resources.openRawResource(R.raw.mytasks)
        var data = 0
        while(data>=0) {
            data = input.read()
            Log.d("data", data.toChar().toString())
        }
        input.close()
    }

    fun writeDataToFile() {
        val output =
            PrintStream(requireContext().openFileOutput("ejemplo.txt", Context.MODE_PRIVATE))
        output.println("Hola mundo!")
        output.close()
    }

    fun readDataFromFile() {
        val f = File(requireContext().filesDir, "ejemplo.txt")
        println("File size : ${f.length()}")
        val input = Scanner(requireContext().openFileInput("ejemplo.txt"))
        input.use {
            while (input.hasNextLine()) {
                val s = input.nextLine()
                if(s!=null)
                    tasks.add(s)
            }
        }
        input.close()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}