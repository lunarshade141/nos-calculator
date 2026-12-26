package org.fossify.math.adapters

import android.graphics.drawable.LayerDrawable
import android.graphics.drawable.RippleDrawable
import android.view.View
import android.view.ViewGroup
import androidx.core.content.res.ResourcesCompat
import androidx.recyclerview.widget.RecyclerView
import org.fossify.commons.extensions.applyColorFilter
import org.fossify.commons.extensions.darkenColor
import org.fossify.commons.extensions.getProperBackgroundColor
import org.fossify.commons.extensions.getProperPrimaryColor
import org.fossify.commons.extensions.getProperTextColor
import org.fossify.math.R
import org.fossify.math.activities.SimpleActivity
import org.fossify.math.databinding.ItemUnitTypeBinding
import org.fossify.math.extensions.getStrokeColor
import org.fossify.math.helpers.converters.Converter

class UnitTypesAdapter(
    val activity: SimpleActivity,
    val items: List<Converter>,
    val itemClick: (id: Int) -> Unit
) :
    RecyclerView.Adapter<UnitTypesAdapter.ViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder =
        ViewHolder(ItemUnitTypeBinding.inflate(activity.layoutInflater, parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.bindView(item, position)
    }

    override fun getItemCount() = items.size

    inner class ViewHolder(private val binding: ItemUnitTypeBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bindView(item: Converter, id: Int): View {
            itemView.apply {
                binding.unitImage.setImageResource(item.imageResId)
                binding.unitLabel.setText(item.nameResId)

                binding.unitBackground.background = ResourcesCompat.getDrawable(
                    resources, R.drawable.nos_converter_card, context.theme
                )
                binding.unitLabel.setTextColor(context.getColor(R.color.nos_text_primary))
                binding.unitLabel.typeface = ResourcesCompat.getFont(context, R.font.nos_sans)
                binding.unitImage.applyColorFilter(context.getColor(R.color.nos_text_primary))

                setOnClickListener {
                    itemClick(id)
                }
            }

            return itemView
        }
    }
}
