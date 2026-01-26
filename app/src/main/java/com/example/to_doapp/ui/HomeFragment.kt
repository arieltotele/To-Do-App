package com.example.to_doapp.ui

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.to_doapp.R
import com.example.to_doapp.databinding.FragmentHomeBinding
import com.example.to_doapp.ui.adapter.TaskAdapter
import com.example.to_doapp.viewmodel.TaskViewModel

class HomeFragment : Fragment(R.layout.fragment_home) {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TaskViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container,
            false)
        val view = binding.root
        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        binding.fabAddTask.setOnClickListener {
            val action = HomeFragmentDirections.toTaskDetailFragment()
            findNavController().navigate(action)
        }

    }

    private fun setupRecyclerView() {
        val adapter = TaskAdapter(
            onItemClick = { task ->
                val action = HomeFragmentDirections.toTaskDetailFragment(currentTask = task)
                findNavController().navigate(action)
            },
            onTaskCompleted = { task ->
                viewModel.deleteTask(task)
            },
            onDeleteClick = { task ->
                viewModel.deleteTask(task)
            }
        )

        binding.rvTasks.layoutManager = LinearLayoutManager(requireContext())
        binding.rvTasks.adapter = adapter

        viewModel.allTask.observe(viewLifecycleOwner) { tasks ->
            adapter.submitList(tasks)

            if (tasks.isEmpty()) {
                binding.tvEmptyMessage.visibility = View.VISIBLE
                binding.rvTasks.visibility = View.GONE
            } else {
                binding.tvEmptyMessage.visibility = View.GONE
                binding.rvTasks.visibility = View.VISIBLE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}