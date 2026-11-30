package com.example.gymlog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.example.gymlog.databinding.ItemExerciseGuideBinding
import com.example.gymlog.model.ExerciseGuide

class ExerciseGuideAdapter(
    private val onFormClick: (ExerciseGuide) -> Unit,
    private val onVideoClick: (ExerciseGuide) -> Unit
) : RecyclerView.Adapter<ExerciseGuideAdapter.ViewHolder>() {

    private var items = emptyList<ExerciseGuide>()

    inner class ViewHolder(private val binding: ItemExerciseGuideBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(item: ExerciseGuide) {
            binding.tvGuideName.text = item.name
            binding.tvGuideMuscle.text = item.muscleGroup
            binding.tvGuideEquipment.text = item.equipment
            binding.chipDifficulty.text = item.difficulty
            binding.tvGuideProTipSnippet.text = item.proTips

            binding.btnViewForm.setOnClickListener { onFormClick(item) }
            binding.btnWatchVideo.setOnClickListener { onVideoClick(item) }
            binding.root.setOnClickListener { onFormClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemExerciseGuideBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    fun setData(newItems: List<ExerciseGuide>) {
        val diffCallback = object : DiffUtil.Callback() {
            override fun getOldListSize(): Int = items.size
            override fun getNewListSize(): Int = newItems.size
            override fun areItemsTheSame(oldPos: Int, newPos: Int): Boolean =
                items[oldPos].id == newItems[newPos].id
            override fun areContentsTheSame(oldPos: Int, newPos: Int): Boolean =
                items[oldPos] == newItems[newPos]
        }
        val diffResult = DiffUtil.calculateDiff(diffCallback)
        this.items = newItems
        diffResult.dispatchUpdatesTo(this)
    }
}
