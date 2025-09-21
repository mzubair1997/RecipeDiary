package com.zubair.recipesdiary;

import android.app.SearchManager;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.widget.GridView;
import android.support.v7.widget.SearchView;


import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;


import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    private String ChefURL ="https://unplumed-masks.000webhostapp.com/recipesdiary/chef_data_fatch.php";
    private Chef_RecyclerView_adapter recyclerView_adapter;
    private RecyclerView recyclerView;
    private ArrayList<Chef_list> chef_lists;
    private SearchView searchView;

    private GridLayoutManager layoutManager;
    View v;


    GridView gridView;

   //String chefname[]={"Cheh Tahir","Shireen","Rida Aftab","Zubaida Tariq","Aslam Raza","Imtiaz Ahmad"};
    //int chefimg[]={R.drawable.cheh_tahir,R.drawable.chef_shireen,R.drawable.rida_aftab,R.drawable.zubaida_tariq,R.drawable.aslam_raza,R.drawable.imtiaz_ahmad};

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        v =inflater.inflate(R.layout.homefragment,container,false);
      //  gridView =(GridView) v.findViewById(R.id.Homegridview);
      //Home_GridAdapter adapter = new Home_GridAdapter(getActivity(),chefimg,chefname);
       // gridView.setAdapter(adapter);

    /*
         gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
             @Override
             public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                 Intent chfrecipe=new Intent(getActivity(),Chef_Recipes.class);
                 startActivity(chfrecipe);
             }
         });
        */

         recyclerView = (RecyclerView) v.findViewById(R.id.home_gird_recyclerview);
         recyclerView.setHasFixedSize(true);
         layoutManager= new GridLayoutManager(getActivity(),2);
         layoutManager.setOrientation(GridLayoutManager.VERTICAL);
         recyclerView.setLayoutManager(layoutManager);
         chef_lists = new ArrayList<Chef_list>();
         Chef_Data();
         recyclerView_adapter = new Chef_RecyclerView_adapter(getActivity(),chef_lists);
         recyclerView.setAdapter(recyclerView_adapter);
         recyclerView_adapter.notifyDataSetChanged();



        return v;
    }
    /*

  public void onCreateOptionsMenu(Menu menu,MenuInflater inflater){
      inflater.inflate(R.menu.searchbar,menu);
      SearchManager searchManager= (SearchManager) getActivity().getSystemService(Context.SEARCH_SERVICE);
      searchView =(SearchView) menu.findItem(R.id.search).getActionView();
      searchView.setSearchableInfo(searchManager.getSearchableInfo(getActivity().getComponentName()));
      searchView.setMaxWidth(Integer.MAX_VALUE);
      searchView.setQueryHint(getString(R.string.search));
      searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
          @Override
          public boolean onQueryTextSubmit(String query) {
              return false;
          }

          @Override
          public boolean onQueryTextChange(String newText) {
              newText=newText.toLowerCase();
              List<Chef_list> myList =new ArrayList<>();
              for (Chef_list chef_lists:chef_lists){
                  String chef_name=chef_lists.getChef_name().toLowerCase();
                  if (chef_name.contains(newText))
                      myList.add(chef_lists);
              }
              recyclerView_adapter.setSearchOperation(myList);

              return false;
          }
      });

      super.onCreateOptionsMenu(menu,inflater);
  }
  */




    public void Chef_Data() {
    JsonArrayRequest arrayRequest = new JsonArrayRequest(ChefURL+"/chef_data_fatch.php",
            new Response.Listener<JSONArray>() {
                @Override
                public void onResponse(JSONArray response) {
                    if (response.length() > 0) {
                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject data = response.getJSONObject(i);
                                Chef_list item = new Chef_list();
                                item.setId(data.getInt("chef_profile_id"));
                                item.setChef_registration_name(data.getString("chef_registration_name"));
                                item.setChef_name(data.getString("chef_name"));
                                item.setEmail(data.getString("email"));
                                item.setDate_of_birth(data.getString("date_of_birth"));
                                item.setSkills(data.getString("skills"));
                                item.setExperience(data.getString("experience"));
                                item.setEducation(data.getString("education"));
                                item.setImage("https://unplumed-masks.000webhostapp.com/recipesdiary/"+data.getString("image"));
                                chef_lists.add(item);
                                recyclerView_adapter.notifyDataSetChanged();
                            } catch (JSONException e) {

                            }
                        }
                    }
                }
            },
            new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error) {

                }
            }){

    };
    Volley.newRequestQueue(getActivity()).add(arrayRequest);
    }


    }

