package com.example.appdoctruyen.data;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;

import androidx.annotation.Nullable;

import com.example.appdoctruyen.model.TaiKhoan;
import com.example.appdoctruyen.model.Truyen;

public class DatabaseDocTruyen extends SQLiteOpenHelper {
    public Context context;
    public static final String DATABASE_NAME = "doctruyen.db";
    public static final int VERSION = 1;

    public static final String TABLE_TAIKHOAN = "taikhoan";
    public static final String ID_TAI_KHOAN = "idtaikhoan";
    public static final String TEN_TAI_KHOAN = "tentaikhoan";
    public static final String MAT_KHAU = "matkhau";
    public static final String EMAIL = "email";
    public static final String PHAN_QUYEN = "phanquyen";

    public static final String TABLE_TRUYEN = "truyen";
    public static final String ID_TRUYEN = "idtruyen";
    public static final String TEN_TRUYEN = "tentruyen";
    public static final String NOI_DUNG = "noidung";
    public static final String IMAGE = "anh";

    public static final String SQLQuery = "CREATE TABLE " + TABLE_TAIKHOAN + " ( " + ID_TAI_KHOAN + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + TEN_TAI_KHOAN + " TEXT UNIQUE, "
            + MAT_KHAU + " TEXT, "
            + EMAIL + " TEXT, "
            + PHAN_QUYEN + " INTEGER) ";

    public static final String SQLQuery1 = "CREATE TABLE " + TABLE_TRUYEN + " ( " + ID_TRUYEN + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + TEN_TRUYEN + " TEXT UNIQUE, "
            + NOI_DUNG + " TEXT, "
            + IMAGE + " TEXT, " + ID_TAI_KHOAN + " INTEGER, FOREIGN KEY (" + ID_TAI_KHOAN + ") REFERENCES " +
            TABLE_TAIKHOAN + "(" + ID_TAI_KHOAN + "))";

    public String SQLQuery2 = "INSERT INTO taikhoan VAlUES (null,'admin','admin','admin@gmail.com',2)";
    public String SQLQuery3 = "INSERT INTO taikhoan VAlUES (null,'thong','thong','thong@gmail.com',1)";
    public String SQLQuery4 = "INSERT INTO taikhoan VAlUES (null,'sss','sss','sss@gmail.com',1)";

    public String SQLQuery5 = "INSERT INTO truyen VALUES (null,'Thám Tử Lừng Danh Conan', ' " +
            "Shinichi Kudo và Ran Mori đi chơi tại công viên giải trí Tropical Land. Trong khi đang vui chơi, họ tình cờ chứng kiến một vụ án mạng. Shinichi nhanh chóng điều tra và tìm ra thủ phạm, chứng tỏ tài năng của mình.\n" +
            "\n" +
            "Tuy nhiên, sau khi giải quyết xong vụ án, Shinichi phát hiện ra một nhóm người đàn ông khả nghi mặc đồ đen đang thực hiện giao dịch bí mật. Bị phát hiện, Shinichi bị một trong số họ tấn công và bị ép uống một loại thuốc độc mới do tổ chức của chúng phát minh.\n" +
            "\n" +
            "Thay vì giết chết Shinichi, loại thuốc này lại biến cậu trở thành một cậu bé 7 tuổi. Để bảo vệ mình và những người xung quanh khỏi tổ chức áo đen, Shinichi lấy tên là Conan Edogawa và đến sống tại nhà thám tử Kogoro Mori, cha của Ran." +
            " ','https://cdnntx.com/nettruyen/thumb/conan-truyen-dai.jpg',1)";
    public String SQLQuery6 = "INSERT INTO truyen VALUES (null,'Doraemon', ' " +
            "Câu chuyện bắt đầu khi Nobita, một cậu bé hậu đậu, gặp rất nhiều rắc rối trong cuộc sống và thường xuyên bị bạn bè bắt nạt. Một ngày nọ, Sewashi từ tương lai xuất hiện cùng với Doraemon, một chú mèo máy có túi thần kỳ chứa đầy những bảo bối hiện đại.\n" +
            "\n" +
            "Sewashi giải thích rằng do sự lười biếng và hậu đậu của Nobita, cuộc sống của gia đình anh trong tương lai gặp rất nhiều khó khăn. Để thay đổi tương lai, Sewashi đã gửi Doraemon về quá khứ để giúp đỡ Nobita trở nên tốt hơn và cải thiện cuộc sống của mình.\n" +
            "\n" +
            "Doraemon bắt đầu giúp Nobita bằng cách sử dụng các bảo bối từ túi thần kỳ của mình. Tuy nhiên, Nobita thường lạm dụng chúng, dẫn đến nhiều tình huống dở khóc dở cười. Trong tập này, người đọc được giới thiệu về một số bảo bối nổi tiếng của Doraemon như \"Cánh cửa thần kỳ\", \"Chong chóng tre\", và nhiều công cụ khác." +
            " ','https://cdnntx.com/nettruyen/thumb/doraemon-plus.jpg',1)";
    public String SQLQuery7 = "INSERT INTO truyen VALUES (null,'Bảy Viên Ngọc Rồng', ' " +
            "Câu chuyện bắt đầu khi Son Goku, một cậu bé sống một mình trong rừng, tình cờ gặp Bulma, một cô gái đang tìm kiếm các viên ngọc rồng. Goku sống đơn giản và không biết nhiều về thế giới bên ngoài, trong khi Bulma là một cô gái thành phố với nhiều kiến thức và công nghệ hiện đại.\n" +
            "\n" +
            "Bulma đang trong hành trình tìm kiếm Bảy Viên Ngọc Rồng, những viên ngọc kỳ diệu khi tập hợp đủ sẽ triệu hồi Rồng Thần, người có thể thực hiện bất kỳ điều ước nào. Bulma phát hiện rằng Goku sở hữu một trong những viên ngọc rồng - viên ngọc 4 sao mà cậu gọi là \"Ông nội\".\n" +
            "\n" +
            "Sau một cuộc gặp gỡ và một số hiểu lầm hài hước, Bulma giải thích cho Goku về sự kỳ diệu của Bảy Viên Ngọc Rồng và thuyết phục cậu cùng tham gia vào cuộc hành trình tìm kiếm các viên ngọc còn lại. Dù ban đầu Goku còn lưỡng lự, cậu quyết định đi theo Bulma vì tò mò và mong muốn có thêm bạn bè.\n" +
            "\n" +
            "Trong tập này, người đọc được giới thiệu về cuộc sống của Goku, tình bạn mới hình thành giữa Goku và Bulma, cùng với sự khởi đầu của một cuộc hành trình phiêu lưu đầy thử thách và kỳ diệu." +
            " ','https://cdnntx.com/nettruyen/thumb/7-vien-ngoc-rong.jpg',1)";
    public String SQLQuery8 = "INSERT INTO truyen VALUES (null,'One Piece', ' " +
            "Câu chuyện bắt đầu với cảnh hồi tưởng về quá khứ của Luffy. Khi còn nhỏ, Luffy rất ngưỡng mộ Shanks và băng hải tặc của ông. Trong một lần bất cẩn, Luffy ăn phải Trái Ác Quỷ Gomu Gomu no Mi, khiến cậu có khả năng co giãn như cao su nhưng mất khả năng bơi.\n" +
            "\n" +
            "Trong một lần gặp nguy hiểm, Shanks đã cứu Luffy khỏi một con quái vật biển, nhưng Shanks bị mất một cánh tay trong quá trình này. Trước khi rời đi, Shanks trao cho Luffy chiếc mũ rơm của mình và hứa rằng một ngày nào đó, Luffy sẽ trở thành một hải tặc vĩ đại và trả lại chiếc mũ này.\n" +
            "\n" +
            "Quay lại hiện tại, Luffy đã lớn và bắt đầu cuộc hành trình của mình để trở thành Vua Hải Tặc. Trên đường đi, cậu gặp Coby, một cậu bé bị ép làm việc cho hải tặc Alvida. Luffy quyết định giúp Coby thoát khỏi Alvida. Với sức mạnh của Trái Ác Quỷ, Luffy dễ dàng đánh bại Alvida và giải cứu Coby.\n" +
            "\n" +
            "Sau đó, Luffy và Coby quyết định cùng nhau đi tìm băng hải tặc của mình. Coby mơ ước trở thành một lính hải quân để chống lại những hải tặc xấu xa. Luffy tiếp tục hành trình tìm kiếm đồng đội để thực hiện ước mơ trở thành Vua Hải Tặc." +
            " ','https://cdnntx.com/nettruyen/thumb/one-piece.jpg',1)";
    public String SQLQuery9 = "INSERT INTO truyen VALUES (null,'Naruto', ' " +
            "Câu chuyện bắt đầu với việc giới thiệu về ngôi làng Lá, nơi mà một con cáo chín đuôi (Cửu Vĩ) đã tấn công từ nhiều năm trước và gây ra sự tàn phá khủng khiếp. Để bảo vệ ngôi làng, Hokage Đệ Tứ đã hy sinh mạng sống của mình để phong ấn con quái vật này vào cơ thể của một đứa trẻ sơ sinh, Naruto Uzumaki.\n" +
            "\n" +
            "Naruto lớn lên mà không biết về sự thật này. Cậu bị dân làng xa lánh và coi thường vì trong cậu chứa đựng con quái vật đã gây ra nhiều đau khổ. Dù vậy, Naruto luôn cố gắng thu hút sự chú ý và mong muốn được công nhận bằng cách gây rối và làm nhiều việc ngốc nghếch.\n" +
            "\n" +
            "Naruto mơ ước trở thành Hokage - người lãnh đạo mạnh nhất của làng, để có thể được mọi người công nhận và tôn trọng. Tuy nhiên, cậu gặp nhiều khó khăn trong việc học tập và thực hành các kỹ năng ninja.\n" +
            "\n" +
            "Trong tập này, Naruto gặp khó khăn trong việc vượt qua kỳ thi tốt nghiệp tại Học viện Ninja. Cậu thất bại trong việc thực hiện kỹ thuật Phân Thân, một kỹ thuật cơ bản mà mọi ninja phải thành thạo. Mizuki, một ninja trong làng, lợi dụng sự ngây thơ của Naruto và lừa cậu lấy cắp cuộn trục chứa những kỹ thuật cấm để giúp cậu qua kỳ thi.\n" +
            "\n" +
            "Sau khi lấy được cuộn trục, Naruto học được kỹ thuật Đa Trùng Ảnh Phân Thân, một kỹ thuật mạnh mẽ nhưng nguy hiểm. Mizuki sau đó tiết lộ cho Naruto sự thật về việc cậu chứa đựng Cửu Vĩ và dự định giết cậu để lấy cuộn trục. Tuy nhiên, thầy giáo Iruka đã kịp thời đến và bảo vệ Naruto. Iruka cũng tiết lộ rằng cậu hiểu và thông cảm cho nỗi đau của Naruto vì Iruka cũng mất cha mẹ trong cuộc tấn công của Cửu Vĩ.\n" +
            "\n" +
            "Cuối cùng, Naruto sử dụng kỹ thuật Đa Trùng Ảnh Phân Thân để đánh bại Mizuki và cứu Iruka. Iruka cảm động trước lòng dũng cảm và quyết tâm của Naruto, và chính thức công nhận cậu là một ninja." +
            " ','https://cdnntx.com/nettruyen/thumb/naruto.jpg',1)";
    public String SQLQuery10 = "INSERT INTO truyen VALUES (null,'Pokémon', ' " +
            "Câu chuyện bắt đầu với việc Ash Ketchum thức dậy vào ngày cậu sẽ chính thức trở thành Nhà Huấn Luyện Pokémon. Tuy nhiên, Ash ngủ quên và đến muộn buổi hẹn với Giáo sư Oak. Khi Ash đến, ba Pokémon khởi đầu (Bulbasaur, Charmander, và Squirtle) đã được các Nhà Huấn Luyện khác chọn hết.\n" +
            "\n" +
            "Giáo sư Oak chỉ còn lại một Pokémon duy nhất - Pikachu. Pikachu ban đầu không tin tưởng và không hợp tác với Ash, từ chối vào Poké Ball và thường xuyên gây ra rắc rối.\n" +
            "\n" +
            "Ash và Pikachu bắt đầu cuộc hành trình của mình. Trên đường đi, Ash gặp nhiều khó khăn khi Pikachu không nghe lời và cả hai bị tấn công bởi một đàn Spearow hung dữ. Ash cố gắng bảo vệ Pikachu nhưng cả hai bị thương và gặp nguy hiểm.\n" +
            "\n" +
            "Trong tình huống nguy cấp, Ash thể hiện lòng dũng cảm và sự bảo vệ Pikachu một cách vô điều kiện. Chính điều này đã làm Pikachu cảm động. Pikachu quyết định chiến đấu để bảo vệ Ash và sử dụng một chiêu sét mạnh mẽ để đánh bại đàn Spearow.\n" +
            "\n" +
            "Kết thúc tập này, Ash và Pikachu gặp một Pokémon huyền thoại, Ho-Oh, bay qua bầu trời. Ash quyết định tiếp tục cuộc hành trình của mình để trở thành Nhà Huấn Luyện Pokémon xuất sắc nhất và khám phá thế giới Pokémon đầy bí ẩn và kỳ thú."
            + " ','https://cdnntx.com/nettruyen/thumb/pokemon-special.jpg',1)";

    public DatabaseDocTruyen(@Nullable Context context) {
        super(context, DATABASE_NAME, null, VERSION);
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQLQuery);
        db.execSQL(SQLQuery1);

        db.execSQL(SQLQuery2);
        db.execSQL(SQLQuery3);

        db.execSQL(SQLQuery4);
        db.execSQL(SQLQuery5);
        db.execSQL(SQLQuery6);
        db.execSQL(SQLQuery7);
        db.execSQL(SQLQuery8);
        db.execSQL(SQLQuery9);
        db.execSQL(SQLQuery10);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TAIKHOAN);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TRUYEN);
        onCreate(db);
    }

    // Thêm tài khoản
    public void addTaiKhoan(TaiKhoan taiKhoan) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TEN_TAI_KHOAN, taiKhoan.getmTenTaiKhoan());
        values.put(MAT_KHAU, taiKhoan.getmMatKhau());
        values.put(EMAIL, taiKhoan.getmEmail());
        values.put(PHAN_QUYEN, taiKhoan.getmPhanQuyen()); // Thêm phân quyền
        db.insert(TABLE_TAIKHOAN, null, values);
        db.close();
    }

    // Sửa tài khoản
    public int updateTaiKhoan(int id, ContentValues values) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.update(TABLE_TAIKHOAN, values, ID_TAI_KHOAN + " = ?", new String[]{String.valueOf(id)});
        db.close();
        return result;
    }

    // Xóa tài khoản
    public void deleteTaiKhoan(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_TAIKHOAN, ID_TAI_KHOAN + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Lấy tất cả tài khoản
    public Cursor getAllTaiKhoan() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_TAIKHOAN, null);
    }

    // Phương thức lấy tài khoản theo tên tài khoản
    public Cursor getTaiKhoanByTentaikhoan(String tentaikhoan) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_TAIKHOAN + " WHERE " + TEN_TAI_KHOAN + " = ?", new String[]{tentaikhoan});
    }



    // Thêm truyện
    public void addTruyen(Truyen truyen) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TEN_TRUYEN, truyen.getTenTruyen());
        values.put(NOI_DUNG, truyen.getNoiDung());
        values.put(IMAGE, truyen.getAnh());
        values.put(ID_TAI_KHOAN, truyen.getID_TK());
        db.insert(TABLE_TRUYEN, null, values);
        db.close();
    }

    // Sửa truyện
    public int updateTruyen(int id, ContentValues values) {
        SQLiteDatabase db = this.getWritableDatabase();
        // cách 1
//        int result = db.update(TABLE_TRUYEN, values, ID_TRUYEN + " = ?", new String[]{String.valueOf(id)});
//        db.close();
//        return result;

        // cách 2
        int res = -1;
        try {
            // Cập nhật bản ghi trong bảng với id đã cho
            res = db.update(TABLE_TRUYEN, values, ID_TRUYEN + " = ?", new String[]{String.valueOf(id)});
            if (res == -1) {
                Log.e("Database Update", "Không thể cập nhật hàng có id: " + id);
            } else {
                Log.d("Database Update", "Đã cập nhật thành công hàng có id: " + id);
            }
        } catch (Exception e) {
            Log.e("Database Update", "Lỗi cập nhật hàng", e);
        } finally {
            db.close();
        }
        return res;
    }

    // Xóa truyện
    public void deleteTruyen(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_TRUYEN, ID_TRUYEN + " = ?", new String[]{String.valueOf(id)});
        db.close();
    }

    // Lấy 3 truyện mới nhất
    public Cursor getNewestTruyen() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_TRUYEN + " ORDER BY " + ID_TRUYEN + " DESC LIMIT 3", null);
    }

    // Lấy tất cả truyện
    public Cursor getAllTruyen() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_TRUYEN, null);
    }

    // Lấy truyện theo id
    public Cursor getTruyenById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM " + TABLE_TRUYEN + " WHERE " + ID_TRUYEN + " = ?", new String[]{String.valueOf(id)});
    }
}