package com.example.myfirstapp;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

public class MediaActivity extends AppCompatActivity {

    private ListView lvAudio;
    private MediaPlayer mediaPlayer;
    private SwipeRefreshLayout swipeRefreshLayout;
    private VideoView videoView;
    private TextView tvCurrentTrack;
    private Button btnPlay, btnPause, btnStop;
    private ProgressBar progressBar;

    // Массивы ресурсов и названий треков
    int[] audioRes = {R.raw.audio1, R.raw.audio2};
    String[] audioTitles = {"Трек 1", "Трек 2"};
    private int currentTrackIndex = -1; // Индекс текущего трека

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_media);

        lvAudio = findViewById(R.id.lvAudio);
        swipeRefreshLayout = findViewById(R.id.swipeRefresh);
        videoView = findViewById(R.id.videoView);
        tvCurrentTrack = findViewById(R.id.tvCurrentTrack);
        btnPlay = findViewById(R.id.btnPlay);
        btnPause = findViewById(R.id.btnPause);
        btnStop = findViewById(R.id.btnStop);
        progressBar = findViewById(R.id.progressBar);

        // Список аудио
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                audioTitles
        );
        lvAudio.setAdapter(adapter);

        lvAudio.setOnItemClickListener((parent, view, position, id) -> {
            currentTrackIndex = position;
            playAudio(audioRes[position]);
            tvCurrentTrack.setText("Сейчас играет: " + audioTitles[position]);
        });

        // Кнопки управления
        btnPlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                    mediaPlayer.start();
                    Toast.makeText(MediaActivity.this, "Продолжение", Toast.LENGTH_SHORT).show();
                } else if (currentTrackIndex != -1) {
                    // Если трек выбран, но mediaPlayer не инициализирован
                    playAudio(audioRes[currentTrackIndex]);
                } else {
                    Toast.makeText(MediaActivity.this, "Выберите трек из списка", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                    mediaPlayer.pause();
                    Toast.makeText(MediaActivity.this, "Пауза", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MediaActivity.this, "Нет активного воспроизведения", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btnStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopAudio();
                tvCurrentTrack.setText("Трек не выбран");
                Toast.makeText(MediaActivity.this, "Стоп", Toast.LENGTH_SHORT).show();
            }
        });

        // Swipe-to-refresh
        swipeRefreshLayout.setOnRefreshListener(() -> {
            stopAudio();
            initVideo(); // перезагрузка видео
            tvCurrentTrack.setText("Трек не выбран");
            Toast.makeText(this, "Обновлено", Toast.LENGTH_SHORT).show();
            swipeRefreshLayout.setRefreshing(false);
        });

        initVideo();
    }

    private void playAudio(int resId) {
        stopAudio(); // остановить предыдущий трек, если он играет
        mediaPlayer = MediaPlayer.create(this, resId);
        mediaPlayer.start();
        Toast.makeText(this, "Воспроизведение...", Toast.LENGTH_SHORT).show();
    }

    private void stopAudio() {
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
        }
    }

    private void initVideo() {
        progressBar.setVisibility(View.VISIBLE); // Показываем прогресс
        Uri uri = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.sample);
        videoView.setVideoURI(uri);
        videoView.setOnPreparedListener(mp -> {
            progressBar.setVisibility(View.GONE); // Скрываем прогресс
            // Запускаем видео, когда оно готово
            videoView.start();
        });
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopAudio();
    }
}