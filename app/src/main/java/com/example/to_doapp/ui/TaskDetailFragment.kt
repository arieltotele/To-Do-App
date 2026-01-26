package com.example.to_doapp.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.to_doapp.R
import com.example.to_doapp.databinding.FragmentTaskDetailBinding
import com.example.to_doapp.viewmodel.TaskViewModel
import com.example.to_doapp.data.local.entities.Task
import com.google.android.material.snackbar.Snackbar

class TaskDetailFragment : Fragment(R.layout.fragment_task_detail) {

    private val args: TaskDetailFragmentArgs by navArgs()
    private var _binding: FragmentTaskDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TaskViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTaskDetailBinding.inflate(inflater, container,
            false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val taskToEdit = args.currentTask

        if (taskToEdit != null) {
            binding.etTitle.setText(taskToEdit.title)
            binding.etDescription.setText(taskToEdit.description)
            binding.btnSave.text = getString(R.string.btn_update)
        }

        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val description = binding.etDescription.text.toString().trim()

            if (title.isNotEmpty()) {
                if (taskToEdit != null) {
                    val updatedTask = taskToEdit.copy(
                        title = title,
                        description = description
                    )
                    viewModel.updateTask(updatedTask)
                    Toast.makeText(requireContext(), "Task updated successfully",
                        Toast.LENGTH_SHORT).show()
                } else {
                    val newTask = Task(title = title, description = description)
                    viewModel.insertTask(newTask)
                    Toast.makeText(requireContext(), "Task created successfully",
                        Toast.LENGTH_SHORT).show()
                }
                findNavController().navigateUp()
            }else{
                Snackbar.make(binding.root, R.string.error_empty_title,
                    Snackbar.LENGTH_LONG).show()
            }
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}