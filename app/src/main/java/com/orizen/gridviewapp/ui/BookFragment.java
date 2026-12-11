package com.orizen.gridviewapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.orizen.gridviewapp.R;

public class BookFragment extends Fragment {

    public static final String ARG_BOOK_TITLE = "bookTitle";
    public static final String ARG_AUTHOR_NAME = "authorName";

    private String bookTitle = "";
    private String authorName = "";

    public BookFragment() {
        // Required empty public constructor
    }

    public static BookFragment newInstance(String bookTitle, String authorName) {
        BookFragment fragment = new BookFragment();
        Bundle args = new Bundle();
        args.putString(ARG_BOOK_TITLE, bookTitle);
        args.putString(ARG_AUTHOR_NAME, authorName);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            bookTitle = getArguments().getString(ARG_BOOK_TITLE, "");
            authorName = getArguments().getString(ARG_AUTHOR_NAME, "");
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_book, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView titleView = view.findViewById(R.id.textViewBookDetailTitle);
        TextView authorView = view.findViewById(R.id.textViewBookDetailAuthor);

        titleView.setText(bookTitle);
        authorView.setText(authorName);
    }
}