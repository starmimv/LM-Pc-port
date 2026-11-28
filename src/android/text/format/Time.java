package android.text.format;

import java.util.Calendar;

/** Implementacion real de android.text.format.Time (hora local). */
public class Time {
    public int second, minute, hour, monthDay, month, year, weekDay, yearDay, isDst;
    public long gmtoff;
    public String timezone = java.util.TimeZone.getDefault().getID();
    public Time() {}
    public Time(String tz) { timezone = tz; }
    public Time(Time o) { set(o); }
    public void set(Time o) { second = o.second; minute = o.minute; hour = o.hour; monthDay = o.monthDay; month = o.month; year = o.year; weekDay = o.weekDay; yearDay = o.yearDay; }
    public void set(long ms) {
        Calendar c = Calendar.getInstance(java.util.TimeZone.getTimeZone(timezone)); c.setTimeInMillis(ms);
        second = c.get(Calendar.SECOND); minute = c.get(Calendar.MINUTE); hour = c.get(Calendar.HOUR_OF_DAY);
        monthDay = c.get(Calendar.DAY_OF_MONTH); month = c.get(Calendar.MONTH); year = c.get(Calendar.YEAR);
        weekDay = c.get(Calendar.DAY_OF_WEEK) - 1; yearDay = c.get(Calendar.DAY_OF_YEAR) - 1;
    }
    public void set(int s, int mi, int h, int d, int mo, int y) { second = s; minute = mi; hour = h; monthDay = d; month = mo; year = y; }
    public void set(int d, int mo, int y) { set(0, 0, 0, d, mo, y); }
    public void setToNow() { set(System.currentTimeMillis()); }
    public long toMillis(boolean ignoreDst) {
        Calendar c = Calendar.getInstance(java.util.TimeZone.getTimeZone(timezone));
        c.clear(); c.set(year, month, monthDay, hour, minute, second); return c.getTimeInMillis();
    }
    public boolean after(Time o) { return toMillis(false) > o.toMillis(false); }
    public boolean before(Time o) { return toMillis(false) < o.toMillis(false); }
    public static int compare(Time a, Time b) { return Long.compare(a.toMillis(false), b.toMillis(false)); }
    public long normalize(boolean b) { long ms = toMillis(b); set(ms); return ms; }
}
