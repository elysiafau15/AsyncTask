package com.example.asynctask;

import android.os.AsyncTask;
import android.widget.TextView;

import java.lang.ref.WeakReference;
import java.util.Random;
import java.util.WeakHashMap;

public class SimpleAsyncTask extends AsyncTask<Void, Void, String> {

    private WeakReference<TextView> textView;

    SimpleAsyncTask(TextView tv) {
        textView = new WeakReference<>(tv);
    }

    @Override
    protected String doInBackground(Void... voids) {

        Random r = new Random();
        int n = r.nextInt(11);

        int s = n*200;

        try {
            Thread.sleep(s);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return "Bangun setelah istirahat selama " + s + " ms";
    }

    @Override
    protected void onPostExecute(String s) {
        textView.get().setText(s);
    }
}