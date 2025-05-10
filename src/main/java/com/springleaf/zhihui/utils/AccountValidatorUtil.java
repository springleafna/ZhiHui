package com.springleaf.zhihui.utils;

import java.util.regex.Pattern;

/**
 * 校验登录账户是手机号/邮箱 工具类
 */
public class AccountValidatorUtil {

    // 中国大陆手机号正则
    private static final String CHINA_PHONE_REGEX = "^1[3-9]\\d{9}$";

    // 邮箱正则（RFC 5322标准）
    private static final String EMAIL_REGEX = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^-]+(?:\\.[a-zA-Z0-9_!#$%&'*+/=?`{|}~^-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,6}$";

    // 预编译正则模式（提升性能）
    private static final Pattern CHINA_PHONE_PATTERN = Pattern.compile(CHINA_PHONE_REGEX);
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    /**
     * 校验是否是中国大陆手机号
     */
    public static boolean isChinaPhone(String account) {
        return account != null && CHINA_PHONE_PATTERN.matcher(account).matches();
    }

    /**
     * 校验是否是邮箱
     */
    public static boolean isEmail(String account) {
        return account != null && EMAIL_PATTERN.matcher(account).matches();
    }

    /**
     * 自动检测账号类型
     * @return 类型枚举或null（无效格式）
     */
    public static AccountType detectAccountType(String account) {
        if (isChinaPhone(account)) {
            return AccountType.CHINA_PHONE;
        } else if (isEmail(account)) {
            return AccountType.EMAIL;
        }
        return null;
    }

    /**
     * 账号类型枚举
     */
    public enum AccountType {
        CHINA_PHONE,
        EMAIL
    }
}
