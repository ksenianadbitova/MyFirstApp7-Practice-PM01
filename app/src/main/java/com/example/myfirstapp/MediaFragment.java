package com.example.myfirstapp;

import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class MediaFragment extends Fragment {

    private ListView lvAudio;
    private MediaPlayer mediaPlayer;
    private VideoView videoView;
    private TextView tvCurrentTrack;
    private Button btnPlay, btnPause, btnStop;

    // Массивы ресурсов и названий треков
    private final int[] audioRes = {R.raw.audio1, R.raw.audio2};
    private final String[] audioTitles = {"Трек 1", "Трек 2"};
    private int currentTrackIndex = -1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_media, container, false);

        lvAudio = view.findViewById(R.id.lvAudio);
        videoView = view.findViewById(R.id.videoView);
        tvCurrentTrack = view.findViewById(R.id.tvCurrentTrack);
        btnPlay = view.findViewById(R.id.btnPlay);
        btnPause = view.findViewById(R.id.btnPause);
        btnStop = view.findViewById(R.id.btnStop);

        // Список аудио
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_list_item_1,
                audioTitles
        );
        lvAudio.setAdapter(adapter);

        lvAudio.setOnItemClickListener((parent, view1, position, id) -> {
            currentTrackIndex = position;
            playAudio(audioRes[position]);
            tvCurrentTrack.setText("▶️ Сейчас играет: " + audioTitles[position]);
        });

        // Кнопки управления
        btnPlay.setOnClickListener(v -> {
            if (mediaPlayer != null && !mediaPlayer.isPlaying()) {
                mediaPlayer.start();
                Toast.makeText(requireContext(), "Продолжение", Toast.LENGTH_SHORT).show();
            } else if (currentTrackIndex != -1) {
                playAudio(audioRes[currentTrackIndex]);
            } else {
                Toast.makeText(requireContext(), "Выберите трек из списка", Toast.LENGTH_SHORT).show();
            }
        });

        btnPause.setOnClickListener(v -> {
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
                Toast.makeText(requireContext(), "Пауза", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(requireContext(), "Нет активного воспроизведения", Toast.LENGTH_SHORT).show();
            }
        });

        btnStop.setOnClickListener(v -> {
            stopAudio();
            tvCurrentTrack.setText("⏹️ Трек остановлен");
            Toast.makeText(requireContext(), "Стоп", Toast.LENGTH_SHORT).show();
        });

        // Запускаем видео
        initVideo();

        return view;
    }

    private void playAudio(int resId) {
        stopAudio();
        mediaPlayer = MediaPlayer.create(requireContext(), resId);
        mediaPlayer.start();

        // Освобождаем ресурсы после завершения
        mediaPlayer.setOnCompletionListener(mp -> {
            tvCurrentTrack.setText("✅ Трек завершен");
        });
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
        try {
            Uri uri = Uri.parse("android.resource://" + requireContext().getPackageName() + "/" + R.raw.sample);
            videoView.setVideoURI(uri);
            videoView.setOnPreparedListener(mp -> {
                videoView.start();
            });
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(requireContext(), "Видео не найдено", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onPause() {
        super.onPause();
        // Останавливаем воспроизведение при уходе с фрагмента
        stopAudio();
        if (videoView != null && videoView.isPlaying()) {
            videoView.pause();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        stopAudio();
        if (videoView != null) {
            videoView.stopPlayback();
        }
    }
}
