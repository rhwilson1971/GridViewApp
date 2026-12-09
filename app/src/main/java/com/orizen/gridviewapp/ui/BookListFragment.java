package com.orizen.gridviewapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.orizen.gridviewapp.R;
import com.orizen.gridviewapp.adapters.BookListAdapter;
import com.orizen.gridviewapp.models.Book;

import java.util.ArrayList;

public class BookListFragment extends Fragment {

    private GridView bookGridView;
    private BookListAdapter adapter;
    private ArrayList<Book> books;

    public BookListFragment() {
        // Required empty public constructor
    }

    public static BookListFragment newInstance() {
        return new BookListFragment();
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_book_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bookGridView = view.findViewById(R.id.bookGridView);
        books = Book.getDummyBooks();
        if (getContext() != null) {
            adapter = new BookListAdapter(requireContext(), R.layout.book_list_item, books);
            bookGridView.setAdapter(adapter);
        }
    }
}
