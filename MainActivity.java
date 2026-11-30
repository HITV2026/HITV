

package com.HITV.hitv;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.*;
import android.net.Uri;
import java.util.ArrayList;public class MainActivity extends Activity {
    int bg = Color.rgb(12, 15, 27);
    int purple = Color.rgb(130, 75, 235);
    LinearLayout content;
    VideoView player;
Uri currentVideoUri;
ArrayList<Uri> favoriteVideos = new ArrayList<>();
   @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
setRequestedOrientation(android.content.pm.ActivityInfo.SCREEN_ORIENTATION_FULL_SENSOR);        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(bg);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(20, 25, 20, 30);

        scroll.addView(content);
        setContentView(scroll);

        TextView logo = text("Hi TV", 32, Color.WHITE, true);
        content.addView(logo);

        TextView slogan = text(
            "Movies and Series • Anytime, Anywhere",
            13, Color.LTGRAY, false
        );
        content.addView(slogan);
EditText searchBox = new EditText(this);

searchBox.setHint("🔍 Search Movies and Series");
searchBox.setHintTextColor(Color.LTGRAY);
searchBox.setTextColor(Color.WHITE);
searchBox.setSingleLine(true);
searchBox.setPadding(15, 10, 15, 10);

GradientDrawable searchBackground = new GradientDrawable();
searchBackground.setColor(Color.rgb(30, 34, 50));
searchBackground.setCornerRadius(18);
searchBox.setBackground(searchBackground);

content.addView(searchBox);
searchBox.setOnEditorActionListener((v, actionId, event) -> {

    String query = searchBox.getText().toString().trim();

    if (!query.isEmpty()) {

        Toast.makeText(
            this,
            "Searching for: " + query,
            Toast.LENGTH_SHORT
        ).show();

    } else {

        Toast.makeText(
            this,
            "Enter a movie or series name",
            Toast.LENGTH_SHORT
        ).show();
    }
    return true;
});
        Button search = button("⌕   Search movies and series");
        content.addView(search);

        addSection("Featured");

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setPadding(20, 25, 20, 25);
        hero.setGravity(Gravity.CENTER_VERTICAL);
        hero.setBackground(round(purple, 20));

        hero.addView(text("WELCOME TO HI TV", 25, Color.WHITE, true));
        hero.addView(text(
            "Discover movies, series and your favorite videos.",
            15, Color.WHITE, false
        ));

        content.addView(hero);

        addSection("Your videos");

        Button local = button("▶   Open video from phone");
        content.addView(local);
        local.setOnClickListener(v -> openVideo());

        addSection("Browse categories");

        String[] categories = {
            "Action", "Drama", "Comedy",
            "Horror", "Adventure", "Sci-Fi"
        };

        HorizontalScrollView horizontal =
            new HorizontalScrollView(this);

        LinearLayout categoryRow = new LinearLayout(this);
        categoryRow.setOrientation(LinearLayout.HORIZONTAL);

        for (String name : categories) {
            Button b = button(name);
            categoryRow.addView(b);
        }

        horizontal.addView(categoryRow);
        content.addView(horizontal);

        addSection("Movies");
        addMovie("🎬", "Discover Movies");
        addMovie("🍿", "Popular Movies");

        addSection("TV Series");
        addMovie("📺", "Discover Series");
        addMovie("⭐", "Popular Series");

        addSection("My Library");

        Button favorites = button("♡   My Favorites");

favorites.setOnClickListener(v -> {
    content.removeAllViews();

    TextView title = text(
        "♡ My Favorites",
        24, Color.WHITE, true
    );
    content.addView(title);

    if (favoriteVideos.isEmpty()) {
        TextView empty = text(
            "No Favorites Yet",
            16, Color.LTGRAY, false
        );
        content.addView(empty);
    } else {
        for (Uri uri : favoriteVideos) {
            Button video = button("▶ Play Favorite");

            video.setOnClickListener(view -> playVideo(uri));

            content.addView(video);
        }
    }

    Button home = button("⌂ Home");
    home.setOnClickListener(view -> recreate());
    content.addView(home);
});

content.addView(favorites);
        TextView footer = text(
            "HI TV • Enjoy Your Entertainment",
            13, Color.LTGRAY, false
        );
        footer.setGravity(Gravity.CENTER);
        content.addView(footer);
    }
    TextView text(String value, int size,
                  int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(null, Typeface.BOLD);
        t.setPadding(0, 8, 0, 8);
        return t;
    }
    Button button(String value) {
        Button b = new Button(this);
        b.setText(value);
        b.setTextColor(Color.WHITE);
        b.setTextSize(14);
        b.setAllCaps(false);
        b.setBackground(round(Color.rgb(35, 40, 60), 14));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-2, -2);
        p.setMargins(0, 8, 10, 8);
        b.setLayoutParams(p);
        return b;
    }
    GradientDrawable round(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(radius);
        return d;
    }
    void addSection(String title) {
        TextView t = text(title, 21, Color.WHITE, true);
        t.setPadding(0, 25, 0, 10);
        content.addView(t);
    }
    void addMovie(String emoji, String name) {
        TextView item = text(
            emoji + "    " + name, 16, Color.WHITE, true
        );
        item.setPadding(18, 18, 18, 18);
        item.setBackground(round(Color.rgb(27, 32, 48), 14));
        LinearLayout.LayoutParams p =
            new LinearLayout.LayoutParams(-1, -2);
        p.setMargins(0, 5, 0, 5);
        content.addView(item, p);
    }
    void openVideo() {
        Intent intent = new Intent(Intent.ACTION_OPEN_DOCUMENT);
        intent.setType("video/*");
        intent.addCategory(Intent.CATEGORY_OPENABLE);
        startActivityForResult(intent, 100);
    }
    @Override
    protected void onActivityResult(
        int requestCode, int resultCode, Intent data
    ) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 100 &&
            resultCode == RESULT_OK &&
            data != null) {
            playVideo(data.getData());
        }
    }
void playVideo(Uri uri) {
    currentVideoUri = uri;
    content.removeAllViews();
player = new VideoView(this);
player.setVideoURI(uri);
    LinearLayout controlsRow = new LinearLayout(this);
    controlsRow.setGravity(Gravity.CENTER);
    controlsRow.setOrientation(LinearLayout.HORIZONTAL);
   Button rotate = button("⟳ Rotate Screen");
    rotate.setOnClickListener(v -> {
        int orientation = getResources().getConfiguration().orientation;

        if (orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE) {
            setRequestedOrientation(android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        } else {
            setRequestedOrientation(android.content.pm.ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE);
        }
    });
    Button back = button("⌂ Home");
    back.setOnClickListener(v -> {
        player.stopPlayback();
        setRequestedOrientation(android.content.pm.ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
        recreate();
    });
    Button series = button("📺 TV Series");

series.setOnClickListener(v -> {
    content.removeAllViews();

    TextView title = text(
        "📺 HI TV Series",
        26, Color.WHITE, true
    );
    content.addView(title);

    TextView subtitle = text(
        "Discover Your Favorite Series",
        15, Color.LTGRAY, false
    );
    content.addView(subtitle);

    String[] categories = {
        "🔥 Action Series",
        "👻 Horror Series",
        "😂 Comedy Series",
        "🎭 Drama Series",
        "🚀 Sci-Fi Series"
    };

    for (String category : categories) {
        Button item = button(category);
        content.addView(item);
    }

    Button home = button("⌂ Home");
    home.setOnClickListener(view -> recreate());
    content.addView(home);
});

content.addView(series);    Button movies = button("🎬 Movies");

movies.setOnClickListener(v -> {
    content.removeAllViews();

    TextView title = text(
        "🎬 HI TV Movies",
        26, Color.WHITE, true
    );
    content.addView(title);

    TextView subtitle = text(
        "Discover Your Movies",
        15, Color.LTGRAY, false
    );
    content.addView(subtitle);

    Button home = button("⌂ Home");
    home.setOnClickListener(view -> recreate());

    content.addView(home);
});

content.addView(movies); String[] categories = {
    "🔥 Action",
    "👻 Horror",
    "😂 Comedy",
    "🌍 Adventure",
    "🎭 Drama",
    "🚀 Science Fiction"
};

for (String category : categories) {

    Button categoryButton = button(category);

    categoryButton.setOnClickListener(view -> {
        Toast.makeText(
            this,
            category + " Movies",
            Toast.LENGTH_SHORT
        ).show();
    });

    content.addView(categoryButton);
}
  Button addFavorite = button("♡ Add to Favorites");

addFavorite.setOnClickListener(v -> {
    if (!favoriteVideos.contains(currentVideoUri)) {
        favoriteVideos.add(currentVideoUri);

        Toast.makeText(
            this,
            "Added to Favorites",
            Toast.LENGTH_SHORT
        ).show();
    } else {
        Toast.makeText(
            this,
            "Already in Favorites",
            Toast.LENGTH_SHORT
        ).show();
    }
});

controlsRow.addView(addFavorite);
  controlsRow.addView(rotate);
    controlsRow.addView(back);
    content.addView(controlsRow);
    player.setMediaController(new MediaController(this));
LinearLayout.LayoutParams videoParams =
        new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.MATCH_PARENT
        );
    videoParams.weight = 1;
    content.addView(player, videoParams);
    player.start();
}
}