package com.example.diceroller.activities;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;

import com.example.diceroller.R;
import com.example.diceroller.lib.Utils;
import com.example.diceroller.model.DiceRoll;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    
    private static final String HISTORY_KEY = "dice_history";
    
    private DiceRoll mDiceRoller;
    private ArrayList<Integer> mNumberHistory;
    
    private RadioGroup diceRadioGroup;
    private TextView resultTextView;
    private ExtendedFloatingActionButton fab;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            setContentView(R.layout.activity_main);

            // Theme provides action bar automatically

            // Initialize model and history
            mDiceRoller = new DiceRoll();
            initializeHistoryList(savedInstanceState, HISTORY_KEY);

            // Initialize UI components
            diceRadioGroup = findViewById(R.id.diceRadioGroup);
            resultTextView = findViewById(R.id.resultTextView);
            fab = findViewById(R.id.fab);

            // Set up FAB click listener
            if (fab != null) {
                fab.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {
                        rollDice();
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(this, getString(R.string.error_app_init, e.getMessage()), Toast.LENGTH_LONG).show();
        }
    }

    private void initializeHistoryList(Bundle savedInstanceState, String key) {
        if (savedInstanceState != null) {
            mNumberHistory = savedInstanceState.getIntegerArrayList(key);
        }
        else {
            String history = PreferenceManager.getDefaultSharedPreferences(this).getString(key, null);
            mNumberHistory = history == null ?
                             new ArrayList<>() : Utils.getNumberListFromJSONString(history);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (mNumberHistory != null) {
            outState.putIntegerArrayList(HISTORY_KEY, mNumberHistory);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        try {
            if (mNumberHistory != null) {
                PreferenceManager.getDefaultSharedPreferences(this)
                        .edit()
                        .putString(HISTORY_KEY, Utils.getJSONStringFromNumberList(mNumberHistory))
                        .apply();
            }
        } catch (Exception e) {
            // Ignore JSON serialization errors
        }
    }

    private void rollDice() {
        try {            
            if (diceRadioGroup == null) {
                Toast.makeText(this, getString(R.string.error_ui_not_init), Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedId = diceRadioGroup.getCheckedRadioButtonId();
            
            if (selectedId == -1) {
                Toast.makeText(this, getString(R.string.error_select_dice), Toast.LENGTH_SHORT).show();
                return;
            }

            int numberOfDice = (selectedId == R.id.oneDieRadio) ? 1 : 2;
            
            mDiceRoller.setNumberOfDice(numberOfDice);
            int result = mDiceRoller.rollDice();
            
            mNumberHistory.add(result);
            
            if (resultTextView != null) {
                resultTextView.setText(getString(R.string.roll_result, result));
            }
            
        } catch (Exception e) {
            Toast.makeText(this, getString(R.string.error_rolling_dice, e.getMessage()), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        try {
            getMenuInflater().inflate(R.menu.menu_main, menu);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        try {
            int id = item.getItemId();

            if (id == R.id.action_show_history) {
                Utils.showInfoDialog(MainActivity.this,
                        "History", mNumberHistory.toString());
                return true;
            } else if (id == R.id.action_clear_history) {
                if (mNumberHistory != null) {
                    mNumberHistory.clear();
                }
                Toast.makeText(this, getString(R.string.history_cleared), Toast.LENGTH_SHORT).show();
                return true;
            } else if (id == R.id.action_about) {
                if (fab != null) {
                    Snackbar.make(fab, getString(R.string.about_text), Snackbar.LENGTH_LONG).show();
                } else {
                    Toast.makeText(this, getString(R.string.about_text), Toast.LENGTH_LONG).show();
                }
                return true;
            }
        } catch (Exception e) {
            Toast.makeText(this, getString(R.string.error_menu, e.getMessage()), Toast.LENGTH_SHORT).show();
        }

        return super.onOptionsItemSelected(item);
    }
}