package com.example.affirmationsapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.affirmationsapp.databinding.ActivityMainBinding;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        List<Affirmation> affirmations = loadAffirmations();
        itemAdapter adapter = new itemAdapter(this, affirmations);
        binding.recyclerView.setAdapter(adapter);
        binding.recyclerView.setHasFixedSize(true);
    }

    private List<Affirmation> loadAffirmations() {
        List<Affirmation> list = new ArrayList<>();
        list.add(new Affirmation(R.string.affirmation1, R.drawable.image1));
        list.add(new Affirmation(R.string.affirmation2, R.drawable.image2));
        list.add(new Affirmation(R.string.affirmation3, R.drawable.image3));
        list.add(new Affirmation(R.string.affirmation4, R.drawable.image4));
        list.add(new Affirmation(R.string.affirmation5, R.drawable.image5));
        list.add(new Affirmation(R.string.affirmation6, R.drawable.image6));
        return list;
    }
}



