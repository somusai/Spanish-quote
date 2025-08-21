package common;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.saapps.spanishmotivationquotes.Businessquotes;
import com.saapps.spanishmotivationquotes.R;

import java.util.List;

/**
 * Created by Belal on 9/5/2017.
 */

public class Quotesarraylist extends ArrayAdapter<Quotes> {

    //the hero list that will be displayed
    private List<Quotes> quotesList;

    //the context object
    private Context mCtx;

    //here we are getting the herolist and context
    //so while creating the object of this adapter class we need to give herolist and context
    public Quotesarraylist(List<Quotes> quotesList, Context mCtx) {
        super(mCtx, R.layout.row_item, quotesList);
        this.quotesList = quotesList;
        this.mCtx = mCtx;
    }

    //this method will return the list item
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        //getting the layoutinflater
        LayoutInflater inflater = LayoutInflater.from(mCtx);

        //creating a view with our xml layout
        View listViewItem = inflater.inflate(R.layout.row_item, null, true);

        //getting text views
        TextView textViewName = listViewItem.findViewById(R.id.textViewName);
        TextView textViewImageUrl = listViewItem.findViewById(R.id.textViewImageUrl);
        ImageView imagev = listViewItem.findViewById(R.id.sharev);

        //Getting the hero for the specified position
        Quotes quotes = quotesList.get(position);

        //setting hero values to textviews
        textViewName.setText(quotes.getName());
        textViewImageUrl.setText(quotes.getImageUrl());
        imagev.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

               /* String quotesd= model.getCourse_name();
               Toast.makeText(context.getApplicationContext(), "clicked on " +quotesd, Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(context.getApplicationContext(), Inspirationstatus.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                context.getApplicationContext().startActivity(intent);*/
                 Resources resources;
                mCtx = LocaleHelper.setLocale(getContext(), "es");
                resources = mCtx.getResources();
                String quotesdata= quotes.getImageUrl();



                Intent sendIntent = new Intent();
                sendIntent.setAction(Intent.ACTION_SEND);
                sendIntent.putExtra(Intent.EXTRA_TEXT,quotesdata);
                sendIntent.setType("text/plain");

                Intent shareIntent = Intent.createChooser(sendIntent, null);
                shareIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                mCtx.startActivity(shareIntent);


            }
        });

        //returning the listitem
        return listViewItem;
    }
}