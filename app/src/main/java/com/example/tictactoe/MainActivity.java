package com.example.tictactoe;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    boolean gameActive = true;
    //Player  meaning
    // 0- x
    // 1- o
    int activeplayer =0;
    int [] gamestate={2,2,2,2,2,2,2,2,2};
    //State meaning
    // 0- x
    // 1- o
    // 2- Null
    int [][] winPositions={{0,1,2},{3,4,5},{6,7,8},
                                {0,3,6},{1,4,7},{2,5,8},
                                {0,4,8},{2,4,6}};
     public void PlayerTag(View view)
    {   ImageView img = (ImageView) view;
        int tappedimage =Integer.parseInt(img.getTag().toString());
        if (!gameActive)
        {
            gameReset(view);

        }
        if( gamestate[tappedimage] == 2 && gameActive)
        {
            gamestate[tappedimage] = activeplayer;
            img.setTranslationY(-1000f);
            if (activeplayer ==0)
            {
                img.setImageResource(R.drawable.x);
                activeplayer =1;
                TextView Status= findViewById(R.id.Status);
                Status.setText("O's Turn-Tap to Play");

            }
            else
            {
                img.setImageResource(R.drawable.o);
                activeplayer =0;
                TextView Status= findViewById(R.id.Status);
                Status.setText("X's Turn-Tap to Play");

            }

        img.animate().translationYBy(1000f).setDuration(300);
        }
        //Check if any player has won
        // Check if any player has won
        for (int[] winPositon : winPositions) {
            if (gamestate[winPositon[0]] == gamestate[winPositon[1]] &&
                    gamestate[winPositon[1]] == gamestate[winPositon[2]] &&
                    gamestate[winPositon[0]] != 2) {

                String winnerStr;
                if (gamestate[winPositon[0]] == 0) {
                    winnerStr = "X Has Won";
                } else {
                    winnerStr = "O Has Won";
                }

                TextView status = findViewById(R.id.Status);
                status.setText(winnerStr);

                gameActive = false;  // stop further moves
            }
        }

// 👉 Now check if it's a draw
        boolean emptySquare = false;
        for (int squareState : gamestate) {
            if (squareState == 2) {
                emptySquare = true;
                break;
            }
        }

        if (!emptySquare && gameActive) {
            // Game is a draw
            gameActive = false;
            String winnerStr = "No one won";
            TextView status = findViewById(R.id.Status);
            status.setText(winnerStr);
        }


    }
    public void gameReset(View view)
    {
        gameActive=true;
        activeplayer=0;
        for (int i=0;i<gamestate.length;i++)
        {
            gamestate[i] = 2;
        }
        ((ImageView)findViewById(R.id.imageView0)).setImageResource(0);
        ((ImageView)findViewById(R.id.imageView1)).setImageResource(0);
        ((ImageView)findViewById(R.id.imageView2)).setImageResource(0);
        ((ImageView)findViewById(R.id.imageView3)).setImageResource(0);
        ((ImageView)findViewById(R.id.imageView4)).setImageResource(0);
        ((ImageView)findViewById(R.id.imageView5)).setImageResource(0);
        ((ImageView)findViewById(R.id.imageView6)).setImageResource(0);
        ((ImageView)findViewById(R.id.imageView7)).setImageResource(0);
        ((ImageView)findViewById(R.id.imageView8)).setImageResource(0);

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}