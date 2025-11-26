package com.example.diceroller.lib;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.example.diceroller.R;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class Utils {

    public static void showInfoDialog(Context context, String strTitle, String strMsg) {
        DialogInterface.OnClickListener listener = new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        };

        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(context);
        alertDialogBuilder.setTitle(strTitle);
        alertDialogBuilder.setIcon(R.mipmap.ic_launcher);
        alertDialogBuilder.setMessage(strMsg);
        alertDialogBuilder.setCancelable(true);
        alertDialogBuilder.setNeutralButton(context.getString(android.R.string.ok), listener);
        alertDialogBuilder.show();
    }

    public static ArrayList<Integer> getNumberListFromJSONString(String gson) {
        Type ArrayListIntegerType = new TypeToken<ArrayList<Integer>>() {}.getType();
        return new Gson().fromJson(gson, ArrayListIntegerType);
    }

    public static String getJSONStringFromNumberList(ArrayList<Integer> numberList) {
        return new Gson().toJson(numberList);
    }

    public static String formatHistory(ArrayList<Integer> history) {
        if (history == null || history.isEmpty()) {
            return "No dice rolls yet!";
        }
        
        StringBuilder formatted = new StringBuilder();
        formatted.append("Roll History (").append(history.size()).append(" rolls):\n\n");
        
        for (int i = 0; i < history.size(); i++) {
            formatted.append(i + 1).append(". ").append(history.get(i)).append("\n");
        }
        
        return formatted.toString();
    }
}