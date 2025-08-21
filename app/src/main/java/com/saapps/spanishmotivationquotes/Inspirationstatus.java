package com.saapps.spanishmotivationquotes;

/*public class Motivationstatusc {
}*/
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.Toast;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;


import common.LocaleHelper;
import common.Quotes;
import common.Quotesarraylist;


public class Inspirationstatus extends Activity {
    private static final String JSON_URL = "\n" +
            "https://dummyjson.com/quotes?limit=323&skip=166";

    //listview object
    ListView listView;

    //the hero list where we will store all the hero objects after parsing json
    List<Quotes> quotesList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.quotesmain);
        listView = (ListView) findViewById(android.R.id.list);
        listView = (ListView) findViewById(R.id.listView);
        quotesList = new ArrayList<>();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(OnBackInvokedDispatcher.PRIORITY_DEFAULT, new OnBackInvokedCallback() {

                        public void onBackInvoked() {
                            Intent i = new Intent(Inspirationstatus.this, Homescreen.class);
                            startActivity(i);
                            finish();
                        }
                    }
            );
        } else {

            Intent i = new Intent(Inspirationstatus.this, Homescreen.class);
            startActivity(i);
            finish();

        }

        loadquotes();


    }

    private void loadquotes() {
        final ProgressBar progressBar = (ProgressBar) findViewById(R.id.progressBar);

        //making the progressbar visible
        progressBar.setVisibility(View.VISIBLE);

        //creating a string request to send request to the url
        StringRequest stringRequest = new StringRequest(Request.Method.GET, JSON_URL,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        //hiding the progressbar after completion
                        progressBar.setVisibility(View.INVISIBLE);


                        try {
                            //getting the whole json object from the response
                            JSONObject obj = new JSONObject(response);

                            //we have the array named hero inside the object
                            //so here we are getting that json array
                            JSONArray heroArray = obj.getJSONArray("quotes");

                            //now looping through all the elements of the json array
                            for (int i = 0; i < heroArray.length(); i++) {
                                //getting the json object of the particular index inside the array
                                JSONObject heroObject = heroArray.getJSONObject(i);



                                //creating a hero object and giving them the values from json object
                                Quotes hero = new Quotes(heroObject.getString("id"), heroObject.getString("quote"));

                                //adding the hero to herolist
                                quotesList.add(hero);
                            }

                            //creating custom adapter object
                            Quotesarraylist adapter = new Quotesarraylist(quotesList, getApplicationContext());

                            //adding the adapter to listview
                            listView.setAdapter(adapter);

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        //displaying the error in toast if occurrs
                        Toast.makeText(getApplicationContext(), error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

        //creating a request queue
        RequestQueue requestQueue = Volley.newRequestQueue(this);

        //adding the string request to request queue
        requestQueue.add(stringRequest);
    }
}
