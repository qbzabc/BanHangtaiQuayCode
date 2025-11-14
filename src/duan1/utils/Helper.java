package duan1.utils;

import duan1.constant.Role;
import duan1.constant.StatusEntity;
import duan1.entity.base.PrimaryEntity;
import java.util.Calendar;
import java.util.UUID;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.Instant;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Locale;
import java.util.Random;

/**
 *
 * @author tuang
 */
public class Helper {

    public static String createUUID() {
        return UUID.randomUUID().toString().toUpperCase();
    }

    public static StatusEntity setDefaultStatus() {
        return StatusEntity.ACTIVE;
    }

    public static StatusEntity getStatus(int i) {
        return i == 0 ? StatusEntity.ACTIVE : StatusEntity.INACTIVE;
    }

    public static int getStatus(StatusEntity status) {
        return StatusEntity.ACTIVE == status ? 0 : 1;
    }

    public static long getCurrentTime() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public static void setPrimaryEntityDatabase(PrimaryEntity primaryEntity, ResultSet res) throws Exception {
        primaryEntity.setId(res.getString("ID"));
        primaryEntity.setStatus(getStatus(res.getInt("trang_thai")));
        primaryEntity.setCreatedDate(res.getLong("created_date"));
    }

    public static String convertTimestampToDate(long timestampMillis) {
        LocalDateTime dateTime = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(timestampMillis),
                ZoneId.of("Asia/Ho_Chi_Minh")
        );
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return dateTime.format(formatter);
    }

    public static String genenrateCodeHoaDon() {
        Random random = new Random();
        int number = random.nextInt(100000000);
        String code = String.format("HD%08d", number);

        return code;
    }

    public static String genenrateCodeSanPham() {
        Random random = new Random();
        int number = random.nextInt(100000000);
        String code = String.format("SP%08d", number);

        return code;
    }

    public static String genenrateCodeSanPhamChiTiet() {
        Random random = new Random();
        int number = random.nextInt(100000000);
        String code = String.format("SPCT%08d", number);

        return code;
    }

    public static String genenrateCodeHoaDonChiTiet() {
        Random random = new Random();
        int number = random.nextInt(1000000);
        String code = String.format("HDCT%06d", number);

        return code;
    }

    public static String genenrateCodeKhachHang() {
        Random random = new Random();
        int number = random.nextInt(100000000);
        String code = String.format("KH%08d", number);

        return code;
    }

    public static String getToday() {
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd").withZone(ZoneId.systemDefault());;
        String formattedDate = today.format(formatter);

        return formattedDate;
    }

    public static String formatDate(long time) {
        Date date = new Date(time);
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        String formattedDate = sdf.format(date);

        return formattedDate;
    }

    public static String formatMoneyVND(String number) {
        return formatMoneyVND(Double.valueOf(number));
    }

    public static String formatMoneyVND(Object number) {
        return formatMoneyVND(number);
    }

    public static String formatMoneyVND(Double number) {
        DecimalFormat formatter = new DecimalFormat("#,###");
        return formatter.format(number);
    }

    public static double convertFormatMoneyToDouble(String str) {
        DecimalFormat formatter = new DecimalFormat("#,###");

        try {
            Number number = formatter.parse(str);
            return number.doubleValue();
        } catch (ParseException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static long parseFormattedCurrency(String formatted) {
        try {
            String cleanNumber = formatted.replaceAll("[^0-9]", "");
            return Long.parseLong(cleanNumber);
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static String formatDateFromDB(String dateStr) {
        try {
            SimpleDateFormat fromFormat = new SimpleDateFormat("yyyyMMddHHmmss");
            SimpleDateFormat toFormat = new SimpleDateFormat("yyyy/MM/dd");
            Date date = fromFormat.parse(dateStr);
            return toFormat.format(date);
        } catch (ParseException e) {
            e.printStackTrace();
            return "Invalid date";
        }
    }

    public static String formatDateFromLong(long timestamp) {
        Date date = new Date(timestamp);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        return sdf.format(date);
    }

    public static Role toRole(String role) {
        return role.toUpperCase().equals("ADMIN") ? Role.ADMIN : Role.STAFF;
    }

    public static String formatMoney(double soTien) {
        DecimalFormat df = new DecimalFormat("#,###.##");
        return df.format(soTien);
    }

    public static long convertDateFromDBToLong(String dateStr) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHH");
            Date date = sdf.parse(dateStr);
            return date.getTime();
        } catch (ParseException e) {
            e.printStackTrace();
            return -1;
        }
    }

}
