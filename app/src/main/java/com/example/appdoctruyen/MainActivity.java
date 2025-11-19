package com.example.appdoctruyen;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import android.widget.ViewFlipper;

import com.example.appdoctruyen.adapter.adapterchuyenmuc;
import com.example.appdoctruyen.adapter.adapterthongtin;
import com.example.appdoctruyen.adapter.adaptertruyen;
import com.example.appdoctruyen.data.DatabaseDocTruyen;
import com.example.appdoctruyen.model.TaiKhoan;
import com.example.appdoctruyen.model.Truyen;
import com.example.appdoctruyen.model.chuyenmuc;
import com.google.android.material.navigation.NavigationView;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private Toolbar toolbar;
    private ViewFlipper viewFlipper;
    private NavigationView navigationView;
    private ListView listView, listViewNew, listviewThongtin, listviewmanhinhchinh;
    private DrawerLayout drawerLayout;
    //Khai báo ở đây để có thể truy cập ở mọi hàm trong Activity
    private ArrayList<chuyenmuc> chuyenmucArrayList;
    private ArrayList<TaiKhoan> taiKhoanArrayList;
    private ArrayList<Truyen> TruyenArrayList;
    //List dữ liệu để đổ vào các Adapter.
    private adaptertruyen adaptertruyen;
    private adapterthongtin adapterthongtin;
    private adapterchuyenmuc adapterchuyenmuc;
    //Adapter dùng để đổ dữ liệu vào ListView.
    private DatabaseDocTruyen databaseDocTruyen;
    private String email;
    private String tentaikhoan;
    private int i, idd;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        databaseDocTruyen = new DatabaseDocTruyen(this);

        // Nhận dữ liệu từ Intent
        Intent intentpq = getIntent();
        i = intentpq.getIntExtra("phanq", 0);
        idd = intentpq.getIntExtra("idd", 0);
        email = intentpq.getStringExtra("email");
        tentaikhoan = intentpq.getStringExtra("tentaikhoan");

        // Khởi tạo và ánh xạ các thành phần giao diện
        initViews();

        // Thiết lập thanh toolbar
        setupActionBar();

        // Thiết lập ViewFlipper
        setupViewFlipper();

        // Thiết lập các sự kiện cho ListView
        setupListViewEvents(i, idd);
    }

    // Phương thức khởi tạo và ánh xạ các thành phần giao diện lấy các View theo ID trong XML.
    private void initViews() {
        toolbar = findViewById(R.id.toolbarmanhinhchinh);
        viewFlipper = findViewById(R.id.viewflipper);
        listViewNew = findViewById(R.id.listviewNew);
        navigationView = findViewById(R.id.navigationview);
        listView = findViewById(R.id.listviewmanhinhchinh);
        drawerLayout = findViewById(R.id.drawerlayout);
        listviewThongtin = findViewById(R.id.listviewThongTin);

        // Thiết lập thông tin người dùng đăng nhập
        //Khởi tạo danh sách tài khoản hiển thị trong NavigationView:
        taiKhoanArrayList = new ArrayList<>();
        taiKhoanArrayList.add(new TaiKhoan(tentaikhoan, email));
        //Adapter để hiển thị thông tin user trong menu trái
        adapterthongtin = new adapterthongtin(this, R.layout.nav_thong_tin, taiKhoanArrayList);
        listviewThongtin.setAdapter(adapterthongtin);

        // Thiết lập chuyên mục
        chuyenmucArrayList = new ArrayList<>();
        chuyenmucArrayList.add(new chuyenmuc(R.drawable.ic_post, "Quản lý Truyện"));
        chuyenmucArrayList.add(new chuyenmuc(R.drawable.baseline_category_24, "Quản lý Thể Loại"));
        chuyenmucArrayList.add(new chuyenmuc(R.drawable.ic_face, "Quản lý Tài Khoản"));
        chuyenmucArrayList.add(new chuyenmuc(R.drawable.ic_login, "Đăng xuất"));

        adapterchuyenmuc = new adapterchuyenmuc(this, R.layout.chuyen_muc, chuyenmucArrayList);
        listView.setAdapter(adapterchuyenmuc);

        // Lấy danh sách truyện mới cập nhật từ database
        TruyenArrayList = new ArrayList<>();
        Cursor cursor1 = databaseDocTruyen.getNewestTruyen();
        while (cursor1.moveToNext()) {
            int id = cursor1.getInt(0);
            String tentruyen = cursor1.getString(1);
            String noidung = cursor1.getString(2);
            String anh = cursor1.getString(3);
            int id_tk = cursor1.getInt(4);
            TruyenArrayList.add(new Truyen(id, tentruyen, noidung, anh, id_tk));
        }
        cursor1.close();

        adaptertruyen = new adaptertruyen(getApplicationContext(), TruyenArrayList);
        listViewNew.setAdapter(adaptertruyen);
    }

    // Phương thức thiết lập thanh toolbar
    private void setupActionBar() {
        setSupportActionBar(toolbar);
        //thiết lập nút của toolbar là true
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        toolbar.setNavigationIcon(android.R.drawable.ic_menu_sort_by_size);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                drawerLayout.openDrawer(GravityCompat.START); //GravityCompat.START làm nó nhảy ra giữa
            }
        });
    }

    // Phương thức thiết lập ViewFlipper
    private void setupViewFlipper() {
        ArrayList<String> mangquangcao = new ArrayList<>();
        mangquangcao.add("https://cdnntx.com/nettruyen/thumb/conan-truyen-dai.jpg");
        mangquangcao.add("https://cdnntx.com/nettruyen/thumb/doraemon-plus.jpg");
        mangquangcao.add("https://cdnntx.com/nettruyen/thumb/7-vien-ngoc-rong.jpg");
        mangquangcao.add("https://cdnntx.com/nettruyen/thumb/one-piece.jpg");
        mangquangcao.add("https://cdnntx.com/nettruyen/thumb/naruto.jpg");
        mangquangcao.add("https://cdnntx.com/nettruyen/thumb/pokemon-special.jpg");

        //cách 1
//        for (int i = 0; i < mangquangcao.size(); i++) {
//            ImageView imageView = new ImageView(getApplicationContext());
//            Picasso.get().load(mangquangcao.get(i)).into(imageView);
//            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
//            viewFlipper.addView(imageView);
//        }

        //cách 2
        //Gán link ảnh vào imageView, rồi gán gán image ra app
        for (String url : mangquangcao) {
            ImageView imageView = new ImageView(getApplicationContext());
            Picasso.get().load(url).into(imageView); //Hàm thư viện của picasso, lấy ảnh từ internet về cho vào imageview
            imageView.setScaleType(ImageView.ScaleType.FIT_XY); //phương thức căn chỉnh tấm hình vừa với khung quảng cáo
            viewFlipper.addView(imageView);
        }

        //Thiết lập tự chạy cho viewFlipper chạy trong 5 giây
        viewFlipper.setFlipInterval(5000);
        viewFlipper.setAutoStart(true);

        //Gọi animation cho in và out, Animation giúp cho nó biến dổi giữa các giao diện hình ảnh
        Animation animation_slide_in = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.slide_in_right);
        Animation animation_slide_out = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.slide_out_right);
        //Gọi animation vào ViewFlipper
        viewFlipper.setInAnimation(animation_slide_in);
        viewFlipper.setOutAnimation(animation_slide_out);
    }

    // Phương thức thiết lập các sự kiện cho ListView
    private void setupListViewEvents(final int userRole, final int userId) {
        // Sự kiện khi nhấn vào mục trong danh sách chuyên mục
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    if (userRole == 2) {
                        Intent intent = new Intent(MainActivity.this, ManTruyen.class);
                        intent.putExtra("Id", userId);
                        startActivity(intent);
                    } else {
                        Toast.makeText(MainActivity.this, "Bạn không có quyền", Toast.LENGTH_SHORT).show();
                    }
                }else if (position == 1) {
                    if (userRole == 2) {
                        Intent intent = new Intent(MainActivity.this, Mantheloai.class);
                        intent.putExtra("Id", userId);
                        startActivity(intent);
                    } else {
                        Toast.makeText(MainActivity.this, "Bạn không có quyền", Toast.LENGTH_SHORT).show();
                    }
                }else if (position == 2) {
                    if (userRole == 2) {
                        Intent intent = new Intent(MainActivity.this, ManTaiKhoan.class);
                        intent.putExtra("Id", userId);
                        startActivity(intent);
                    } else {
                        Toast.makeText(MainActivity.this, "Bạn không có quyền", Toast.LENGTH_SHORT).show();
                    }
                } else if (position == 3) {
                    finish();
                }
            }
        });

        // Sự kiện khi nhấn vào mục trong danh sách truyện mới cập nhật
        listViewNew.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                handleTruyenItemClick(position);
            }
        });
    }

    // Phương thức xử lý khi nhấn vào mục trong danh sách truyện mới
    private void handleTruyenItemClick(int position) {
        Intent intent = new Intent(MainActivity.this, ManNoiDungTruyen.class);
        String tentruyen = TruyenArrayList.get(position).getTenTruyen();
        String noidung = TruyenArrayList.get(position).getNoiDung();
        int ID = TruyenArrayList.get(position).getID();
        int phanq = getIntent().getIntExtra("phanq", 0); // Lấy giá trị phân quyền từ Intent
        int idd = getIntent().getIntExtra("idd", 0);     // Lấy giá trị idd từ Intent

        // Truyền thông tin tên truyện, nội dung, phân quyền và idd
        intent.putExtra("tentruyen", tentruyen);
        intent.putExtra("noidung", noidung);
        intent.putExtra("phanq", phanq); // Truyền giá trị phân quyền
        intent.putExtra("idd", idd);     // Truyền giá trị idd

        // Truyền thêm thông tin tên tài khoản
        intent.putExtra("tentaikhoan", tentaikhoan);

        // Truyền thêm thông tin ID
        intent.putExtra("ID", ID);

        startActivity(intent);
    }


    // Nạp menu tìm kiếm vào actionbar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mymenu, menu);
        return true;
    }

    // Bắt sự kiện khi click vào menu
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu1) {
            Intent intent = new Intent(this, ManTimKiem.class);
            int phanq = getIntent().getIntExtra("phanq", 0); // Lấy giá trị phân quyền từ Intent
            int idd = getIntent().getIntExtra("idd", 0);     // Lấy giá trị idd từ Intent

            // Truyền thông tin tên truyện, nội dung, phân quyền và idd
            intent.putExtra("phanq", phanq); // Truyền giá trị phân quyền
            intent.putExtra("idd", idd);     // Truyền giá trị idd

            // Truyền thêm thông tin tên tài khoản
            intent.putExtra("tentaikhoan", tentaikhoan);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}