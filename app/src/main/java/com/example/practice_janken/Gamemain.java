package com.example.practice_janken;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Collections;
import java.util.List;
import java.util.Random;

import java.util.List;
import java.util.Arrays;
import java.util.*;

public class Gamemain extends AppCompatActivity {

    private Button paaBTN;
    private Button guuBTN;

    private Button chokiBTN;

    private TextView resultview;

    private ImageView sazae_san;

    public class RandomValues {
        public String assignRandomHand() {
            String[] hands = {"グー", "チョキ", "パー"};
            Random rand = new Random();
            return hands[rand.nextInt(hands.length)];
        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_view);

        paaBTN = findViewById(R.id.mainView_paa);
        guuBTN = findViewById(R.id.mainView_guu);
        chokiBTN = findViewById(R.id.mainView_choki);

        resultview = findViewById(R.id.result);
        sazae_san = findViewById(R.id.CPU_view);


        //RandomValues rv = new RandomValues();
        //String result_CPU = rv.assignRandomHand();
        //resultview.setText(result_CPU);

        paaBTN.setOnClickListener(View ->{
            main_janken("パー");
        });

        guuBTN.setOnClickListener(View ->{
            main_janken("グー");
        });

        chokiBTN.setOnClickListener(View ->{
            main_janken("チョキ");
        });


    }

    RandomValues rv = new RandomValues();
    public void main_janken(String i) {
        String result_CPU = rv.assignRandomHand();

       if ("グー".equals(result_CPU)) {
           //グーの画像表示
           sazae_san.setImageResource(R.drawable.goo);

            if ("グー".equals(i)) {
               resultview.setText("あいこです");
           } else if ("チョキ".equals(i)) {
               resultview.setText("あんたの負け！");
           } else if ("パー".equals(i)){
               resultview.setText("あんたの勝ちや！！");
           }

       }
        if ("チョキ".equals(result_CPU)) {
            sazae_san.setImageResource(R.drawable.choki);

            if ("チョキ".equals(i)) {
                resultview.setText("あいこです");
            } else if ("パー".equals(i)) {
                resultview.setText("あんたの負け！");
            } else if ("グー".equals(i)){
                resultview.setText("あんたの勝ちや！！");
            }

        }
        if ("パー".equals(result_CPU)) {
            sazae_san.setImageResource(R.drawable.paa);

            if ("パー".equals(i)) {
                resultview.setText("あいこです");
            } else if ("グー".equals(i)) {
                resultview.setText("あんたの負け！");
            } else if ("チョキ".equals(i)){
                resultview.setText("あんたの勝ちや！！");
            }

        }


    }



}