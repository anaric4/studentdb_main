package com.example.studentdatabasefinal; // Make sure this matches your actual package name

import android.graphics.Rect;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class VerticalSpacingItemDecoration extends RecyclerView.ItemDecoration {

    private final int verticalSpaceHeight;

    // Constructor to receive the desired height of the space
    public VerticalSpacingItemDecoration(int verticalSpaceHeight) {
        this.verticalSpaceHeight = verticalSpaceHeight;
    }

    // This function is called for every item in the RecyclerView
    @Override
    public void getItemOffsets(
            @NonNull Rect outRect, // The object used to define the spacing
            @NonNull View view,
            @NonNull RecyclerView parent,
            @NonNull RecyclerView.State state
    ) {
        // Set the bottom offset (space) for the current item view
        outRect.bottom = verticalSpaceHeight;

        // The space below one item creates the gap before the next item.
    }
}