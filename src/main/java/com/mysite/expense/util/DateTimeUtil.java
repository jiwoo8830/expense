package com.mysite.expense.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.sql.Date;

//자바 날짜 date 를 문자열 포맷으로 변환하는 스태틱 메서드

public class DateTimeUtil {


    public static String convertDateToString(Date date){
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy년 MM월 dd일");
        return sdf.format(date);
    }

    //문자열날짜 => sql Date 날짜
    public static Date convertStringToDate(String dateString) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        java.util.Date date = sdf.parse(dateString);
        return new Date(date.getTime());
    }

    //날짜를 폼의 입려 형식으로 바꿔줌
    public static String convertDateToInput(Date date) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        return sdf.format(date);
    }
}

