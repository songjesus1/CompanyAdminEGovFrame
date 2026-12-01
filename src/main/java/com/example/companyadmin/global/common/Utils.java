package com.example.companyadmin.global.common;

public class Utils {
    //useYn 컬럼을 사용여부에 따라 '사용' 또는 '미사용'으로 반환
    public static String getUseYnResponse(String useYn){
        if("Y".equals(useYn)){
            return "사용";
        }

        return "미사용";
    }
}
