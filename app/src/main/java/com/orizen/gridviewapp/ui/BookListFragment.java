package com.orizen.gridviewapp.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.orizen.gridviewapp.R;
import com.orizen.gridviewapp.activities.ManageBookItemActivity;
import com.orizen.gridviewapp.adapters.BookListAdapter;
import com.orizen.gridviewapp.models.Book;

import java.util.ArrayList;

public class BookListFragment extends Fragment {

    private GridView bookGridView;
    private BookListAdapter adapter;
    private ArrayList<Book> books;
    private ActivityResultLauncher<Intent> addBookLauncher;

    public BookListFragment() {
        // Required empty public constructor
    }

    public static BookListFragment newInstance() {
        return new BookListFragment();
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        addBookLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        String title = data.getStringExtra("BOOK_TITLE");
                        String author = data.getStringExtra("BOOK_AUTHOR");
                        long id = data.getLongExtra("BOOK_ID", 0);

                        if (title != null && !title.trim().isEmpty()) {
                            Book book = new Book(id, title, author != null ? author : "");
                            books.add(book);
                            adapter.notifyDataSetChanged();
                        }
                    }
                });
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
        adapter = new BookListAdapter(requireContext(), R.layout.book_list_item, books);
        bookGridView.setAdapter(adapter);

        bookGridView.setOnItemClickListener((parent, itemView, position, id) -> {
            Book selectedBook = books.get(position);
            Bundle args = new Bundle();
            args.putString(BookFragment.ARG_BOOK_TITLE, selectedBook.getBookTitle());
            args.putString(BookFragment.ARG_AUTHOR_NAME, selectedBook.getAuthorName());
            NavHostFragment.findNavController(this)
                    .navigate(R.id.action_bookListFragment_to_bookFragment, args);
        });

        FloatingActionButton fabAdd = view.findViewById(R.id.fabAdd);
        fabAdd.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), ManageBookItemActivity.class);
            addBookLauncher.launch(intent);
        });
    }
}
