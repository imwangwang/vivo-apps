package com.vivo.xmp.impl;

import android.text.format.Time;
import com.vivo.xmp.XMPDateTime;
import com.vivo.xmp.XMPException;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;

/* loaded from: classes5.dex */
public class XMPDateTimeImpl implements XMPDateTime {
    public TimeZone vcbyte;
    public int vccase;
    public int vcdo;
    public int vcfor;
    public int vcif;
    public int vcint;
    public int vcnew;
    public int vctry;

    public XMPDateTimeImpl() {
        this.vcdo = 0;
        this.vcif = 0;
        this.vcfor = 0;
        this.vcint = 0;
        this.vcnew = 0;
        this.vctry = 0;
        this.vcbyte = TimeZone.getTimeZone(Time.TIMEZONE_UTC);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        long timeInMillis = getCalendar().getTimeInMillis() - ((XMPDateTime) obj).getCalendar().getTimeInMillis();
        return timeInMillis != 0 ? (int) (timeInMillis % 2) : (int) ((this.vccase - r6.getNanoSecond()) % 2);
    }

    @Override // com.vivo.xmp.XMPDateTime
    public Calendar getCalendar() {
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        gregorianCalendar.setTimeZone(this.vcbyte);
        gregorianCalendar.set(1, this.vcdo);
        gregorianCalendar.set(2, this.vcif - 1);
        gregorianCalendar.set(5, this.vcfor);
        gregorianCalendar.set(11, this.vcint);
        gregorianCalendar.set(12, this.vcnew);
        gregorianCalendar.set(13, this.vctry);
        gregorianCalendar.set(14, this.vccase / 1000000);
        return gregorianCalendar;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public int getDay() {
        return this.vcfor;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public int getHour() {
        return this.vcint;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public String getISO8601String() {
        return ISO8601Converter.render(this);
    }

    @Override // com.vivo.xmp.XMPDateTime
    public int getMinute() {
        return this.vcnew;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public int getMonth() {
        return this.vcif;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public int getNanoSecond() {
        return this.vccase;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public int getSecond() {
        return this.vctry;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public TimeZone getTimeZone() {
        return this.vcbyte;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public int getYear() {
        return this.vcdo;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public void setDay(int i) {
        if (i < 1) {
            this.vcfor = 1;
        } else if (i > 31) {
            this.vcfor = 31;
        } else {
            this.vcfor = i;
        }
    }

    @Override // com.vivo.xmp.XMPDateTime
    public void setHour(int i) {
        this.vcint = Math.min(Math.abs(i), 23);
    }

    @Override // com.vivo.xmp.XMPDateTime
    public void setMinute(int i) {
        this.vcnew = Math.min(Math.abs(i), 59);
    }

    @Override // com.vivo.xmp.XMPDateTime
    public void setMonth(int i) {
        if (i < 1) {
            this.vcif = 1;
        } else if (i > 12) {
            this.vcif = 12;
        } else {
            this.vcif = i;
        }
    }

    @Override // com.vivo.xmp.XMPDateTime
    public void setNanoSecond(int i) {
        this.vccase = i;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public void setSecond(int i) {
        this.vctry = Math.min(Math.abs(i), 59);
    }

    @Override // com.vivo.xmp.XMPDateTime
    public void setTimeZone(TimeZone timeZone) {
        this.vcbyte = timeZone;
    }

    @Override // com.vivo.xmp.XMPDateTime
    public void setYear(int i) {
        this.vcdo = Math.min(Math.abs(i), 9999);
    }

    public String toString() {
        return getISO8601String();
    }

    public XMPDateTimeImpl(Calendar calendar) {
        this.vcdo = 0;
        this.vcif = 0;
        this.vcfor = 0;
        this.vcint = 0;
        this.vcnew = 0;
        this.vctry = 0;
        this.vcbyte = TimeZone.getTimeZone(Time.TIMEZONE_UTC);
        Date time = calendar.getTime();
        TimeZone timeZone = calendar.getTimeZone();
        GregorianCalendar gregorianCalendar = (GregorianCalendar) Calendar.getInstance(Locale.US);
        gregorianCalendar.setGregorianChange(new Date(Long.MIN_VALUE));
        gregorianCalendar.setTimeZone(timeZone);
        gregorianCalendar.setTime(time);
        this.vcdo = gregorianCalendar.get(1);
        this.vcif = gregorianCalendar.get(2) + 1;
        this.vcfor = gregorianCalendar.get(5);
        this.vcint = gregorianCalendar.get(11);
        this.vcnew = gregorianCalendar.get(12);
        this.vctry = gregorianCalendar.get(13);
        this.vccase = gregorianCalendar.get(14) * 1000000;
        this.vcbyte = gregorianCalendar.getTimeZone();
    }

    public XMPDateTimeImpl(Date date, TimeZone timeZone) {
        this.vcdo = 0;
        this.vcif = 0;
        this.vcfor = 0;
        this.vcint = 0;
        this.vcnew = 0;
        this.vctry = 0;
        this.vcbyte = TimeZone.getTimeZone(Time.TIMEZONE_UTC);
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
        gregorianCalendar.setTime(date);
        this.vcdo = gregorianCalendar.get(1);
        this.vcif = gregorianCalendar.get(2) + 1;
        this.vcfor = gregorianCalendar.get(5);
        this.vcint = gregorianCalendar.get(11);
        this.vcnew = gregorianCalendar.get(12);
        this.vctry = gregorianCalendar.get(13);
        this.vccase = gregorianCalendar.get(14) * 1000000;
        this.vcbyte = timeZone;
    }

    public XMPDateTimeImpl(String str) throws XMPException {
        this.vcdo = 0;
        this.vcif = 0;
        this.vcfor = 0;
        this.vcint = 0;
        this.vcnew = 0;
        this.vctry = 0;
        this.vcbyte = TimeZone.getTimeZone(Time.TIMEZONE_UTC);
        ISO8601Converter.parse(str, this);
    }
}
