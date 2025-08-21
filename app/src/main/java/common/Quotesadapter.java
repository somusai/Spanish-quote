package common;

/*public class Quotesadapter {
}*/
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;


import com.saapps.spanishmotivationquotes.Attitude;
import com.saapps.spanishmotivationquotes.Homescreen;
import com.saapps.spanishmotivationquotes.Inspirationstatus;
import com.saapps.spanishmotivationquotes.R;

import java.util.ArrayList;

public class Quotesadapter extends RecyclerView.Adapter<Quotesadapter.ViewHolder> {

     private final ArrayList<Quotesmodal> courseModelArrayList;
    Context context;
    // Constructor
    public Quotesadapter(Context context, ArrayList<Quotesmodal> courseModelArrayList) {
        this.context = context;
        this.courseModelArrayList = courseModelArrayList;
    }

    @Override
    public Quotesadapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        // to inflate the layout for each item of recycler view.
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.card_layout, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(Quotesadapter.ViewHolder holder, int position) {
        // to set data to textview and imageview of each card layout
        Quotesmodal model = courseModelArrayList.get(position);
        holder.courseNameTV.setText(model.getCourse_name());
      /*  holder.courseRatingTV.setText("" + model.getCourse_rating());
        holder.courseIV.setImageResource(model.getCourse_image());*/

        holder.courseIV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

               /* String quotesd= model.getCourse_name();
               Toast.makeText(context.getApplicationContext(), "clicked on " +quotesd, Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(context.getApplicationContext(), Inspirationstatus.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                context.getApplicationContext().startActivity(intent);*/
                String quotesdata= model.getCourse_name();
                Intent sendIntent = new Intent();
                sendIntent.setAction(Intent.ACTION_SEND);
                sendIntent.putExtra(Intent.EXTRA_TEXT,quotesdata);
                sendIntent.setType("text/plain");

                Intent shareIntent = Intent.createChooser(sendIntent, null);
                context.startActivity(shareIntent);


            }
        });
    }

    @Override
    public int getItemCount() {
        // this method is used for showing number of card items in recycler view
        return courseModelArrayList.size();
    }

    // View holder class for initializing of your views such as TextView and Imageview
    public static class ViewHolder extends RecyclerView.ViewHolder {
       private final ImageView courseIV;
        private final TextView courseNameTV;
        //private final TextView courseRatingTV;
        private Context context;

        public ViewHolder(View itemView) {
            super(itemView);
            courseIV = itemView.findViewById(R.id.idIVCourseImage);
            courseNameTV = itemView.findViewById(R.id.idTVCourseName);
          //  courseRatingTV = itemView.findViewById(R.id.idTVCourseRating);

        }
    }
}