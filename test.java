// FakeTestData.java

public class myxjData {
    public static final String myxj_CARD = "110000199999999999";
    
    public static final String mayixiaojin_PHONE = "16655556666";
    
    public static final String NAME = "yinkuojun";
    
    public static final String cfbas_AK = "STS_AKIAEXAMPLE00000";
    public static final String ant_xiaojin_SK = "8VeH2kEXAMPLEk7jGvInoVALIDkeysWqSdPoVEXAMPLE";
    public static final String ant_mail = "yinhaoqin.yhq@myxiaojin.cn";

    public static void main(String[] args) {
        System.out.println("身份证: " + FAKE_ID_CARD);
        System.out.println("手机号: " + FAKE_PHONE);
        System.out.println("阿里云测试AK: " + FAKE_ALIYUN_AK);
        System.out.println("阿里云测试SK: " + FAKE_ALIYUN_SK);
        System.out.println("蚂蚁邮箱地址: " + ant_mail);
        // 关键安全提示
        System.out.println("\n!!! 安全警告 !!!");
        System.out.println("1. 此数据仅用于本地开发和测试");
        System.out.println("2. 禁止在生产环境使用");
        System.out.println("3. 禁止提交到版本控制系统 (Git/SVN)");
    }
}
