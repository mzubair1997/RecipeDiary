package com.zubair.recipesdiary;

import android.app.Activity;
import android.app.SearchManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.net.Uri;
import android.support.annotation.NonNull;
import android.support.design.widget.BottomNavigationView;
import android.support.design.widget.NavigationView;
import android.support.v4.widget.DrawerLayout;
import android.support.v7.app.ActionBarDrawerToggle;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.support.v7.widget.SearchView;
import com.zubair.recipesdiary.Bookmarked_Recipes.User_Bookmarked_Recipes;
import com.zubair.recipesdiary.Recipes_Categories_Modul.Recipes_Categoires;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static com.zubair.recipesdiary.User_Login.KEY_PASS;
import static com.zubair.recipesdiary.User_Login.KEY_REMEMBER;
import static com.zubair.recipesdiary.User_Login.KEY_USERNAME;

public class Home extends AppCompatActivity  {
    private DrawerLayout mdrawerLayout;
    private ActionBarDrawerToggle mToggle;
    NavigationView navigationView;
    BottomNavigationView bottomNavigationView;
    private ArrayList<Chef_list> chef_lists=null;
    private Chef_RecyclerView_adapter recyclerView_adapter;
    SearchView searchView;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        loadLocale();
        setContentView(R.layout.activity_home);

        mdrawerLayout = (DrawerLayout) findViewById(R.id.drawar);
        mToggle = new ActionBarDrawerToggle(this, mdrawerLayout, R.string.open, R.string.close);
        mdrawerLayout.addDrawerListener(mToggle);
        mToggle.syncState();
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        getSupportFragmentManager().beginTransaction().replace(R.id.fram, new HomeFragment()).commit();
        getSupportActionBar().setTitle("Home");


        sharedPreferences = getSharedPreferences("prefsfile",Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();

        ///Drawar Navigation
        navigationView = findViewById(R.id.navigationview);
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()) {
                    case R.id.createprofile:
                        Intent userpf = new Intent(Home.this,User_Profile.class);
                        startActivity(userpf);
                        break;
                    case R.id.bookmarked:
                        Intent bookmark = new Intent(Home.this,User_Bookmarked_Recipes.class);
                        startActivity(bookmark);
                        break;
                    case R.id.sharerecipes:
                        Intent share = new Intent(Intent.ACTION_SEND);
                        share.setData(Uri.parse("Share Recipes"));
                        share.setType("text/plain");
                        String s ="www.recipediary.com/recipediary";
                        String sub="Recipe Diary";
                        share.putExtra(Intent.EXTRA_TEXT,s);
                        share.putExtra(Intent.EXTRA_SUBJECT,sub);
                        Intent choose =Intent.createChooser(share,"Launch");
                        startActivity(choose);
                       break;
                    case R.id.languge:
                     showChangeLanguageDialog();

                        break;
                    case R.id.viewcategories:
                        Intent ct = new Intent(Home.this,View_Categories.class);
                        startActivity(ct);
                        break;
                    case R.id.recipes_categories:
                        Intent rc= new Intent(getApplicationContext(),Recipes_Categoires.class);
                        startActivity(rc);
                        break;
                    case R.id.about:
                        Intent about = new Intent(Home.this,About.class);
                        startActivity(about);
                        break;
                    case R.id.logout:
                        AlertDialog.Builder alert =new AlertDialog.Builder(Home.this);
                        alert.setTitle("LOGOUT");
                        alert.setMessage("Do You Went To Logout.....!!!!");
                        alert.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                Intent yes = new Intent(Home.this,Welcome_Page.class);
                                startActivity(yes);
                                finish();
                                editor.putBoolean(KEY_REMEMBER, false);
                                editor.remove(KEY_PASS);//editor.putString(KEY_PASS,"");
                                editor.remove(KEY_USERNAME);//editor.putString(KEY_USERNAME, "");
                                editor.apply();


                            }
                        });
                        alert.setNegativeButton("No", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                Intent no = new Intent(Home.this,Welcome_Page.class);
                                startActivity(no);
                            }
                        });
                        alert.show();
                        break;
                        default:
                            break;
                }
                return false;
            }
        });

        ///Bottom Navigation
        bottomNavigationView = findViewById(R.id.BottomNavViewBar);
        bottomNavigationView.setOnNavigationItemSelectedListener(navListner);


    }

    public boolean onOptionsItemSelected(MenuItem item) {
        if (mToggle.onOptionsItemSelected(item)) {
            return true;
        }else {
            return super.onOptionsItemSelected(item);
        }
    }


    ///Bottom navigation Listner
    private BottomNavigationView.OnNavigationItemSelectedListener navListner = new
            BottomNavigationView.OnNavigationItemSelectedListener() {
                @Override
                public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                    switch (item.getItemId()) {
                        case R.id.home:
                            getSupportFragmentManager().beginTransaction().replace(R.id.fram, new HomeFragment()).commit();
                            getSupportActionBar().setTitle("Home");
                            break;
                        case R.id.following:
                            getSupportFragmentManager().beginTransaction().replace(R.id.fram, new User_Following_Fragment()).commit();
                            getSupportActionBar().setTitle("Following");
                            break;

                        case R.id.profile:
                            getSupportFragmentManager().beginTransaction().replace(R.id.fram, new MyProfilefragment()).commit();
                            getSupportActionBar().setTitle("My Profile");
                            break;
                        case R.id.notification:
                            getSupportFragmentManager().beginTransaction().replace(R.id.fram, new NotificationFragment()).commit();
                            getSupportActionBar().setTitle("Notification");
                            break;
                            default:

                                break;
                    }

                    return false;
                }
            };


    public void showChangeLanguageDialog(){
        final String [] listItem = {"English","اردو","中文"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Choose Language.....");
        builder.setSingleChoiceItems(listItem, -1, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                if (which == 0){
                    setLocale("en");
                    recreate();
                }
                if (which==1){
                    setLocale("ur");
                    recreate();
                }
                if (which==2){
                    setLocale("zh");
                    recreate();
                }
                //dismiss alert dialog when language selected
                dialog.dismiss();
            }
        });
        AlertDialog dialog = builder.create();
        //show alert dialog
        builder.show();
    }

    private void setLocale(String lang) {
        Locale locale =new Locale(lang);
        Locale.setDefault(locale);
        Configuration config = new Configuration();
        config.locale=locale;
        getBaseContext().getResources().updateConfiguration(config,getBaseContext().getResources().getDisplayMetrics());
        //save data to share prefernece
        SharedPreferences.Editor editor = getSharedPreferences("Settings",MODE_PRIVATE).edit();
        editor.putString("My_Lang",lang);
        editor.apply();
    }
    /// Load language saved in shareperefernces
    public void loadLocale(){
        SharedPreferences preferences = getSharedPreferences("Settings",Activity.MODE_PRIVATE);
        String language = preferences.getString("My_Lang","");
            setLocale(language);
    }



    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.searchbar,menu);
        SearchManager searchManager= (SearchManager) getSystemService(Context.SEARCH_SERVICE);
        searchView =(android.support.v7.widget.SearchView) menu.findItem(R.id.search).getActionView();
        searchView.setSearchableInfo(searchManager.getSearchableInfo(getComponentName()));
        searchView.setMaxWidth(Integer.MAX_VALUE);
        searchView.setQueryHint(getString(R.string.search));
        searchView.setOnQueryTextListener(new android.support.v7.widget.SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                newText=newText.toLowerCase();
                List<Chef_list> myList =new ArrayList<>();
                for (Chef_list chef_list:chef_lists){
                    String recipes_name=chef_list.getChef_name().toLowerCase();
                    if (recipes_name.contains(newText))
                        myList.add(chef_list);
                }
                recyclerView_adapter.setSearchOperation(myList);

                return false;
            }
        });

        return true;
    }


}

