package utilities.commonHelper;

public class Global {
    private static final ThreadLocal<Global> instance = ThreadLocal.withInitial(Global::new);
    private String password;
    private String name;
    private String mobileNumber;
    private String email;
    private String nid;

    // Private constructor to prevent direct instantiation
    private Global() {}

    // Thread-safe per-thread instance
    public static Global getInstance() {
        return instance.get();
    }

    public static void clear() {
        instance.remove();
    }
    public void setPassword() {
        this.password = RandomSource.generateRandomPassword();
    }
    public void setName() {
        this.name = RandomSource.generateRandomName();
    }
    public void setEmail() {
        this.email = RandomSource.generateRandomEmail();
    }

    public void setNID() {
        this.nid = RandomSource.generateRandomNID();
    }
    public void setMobileNumber() {
        this.mobileNumber = RandomSource.generateRandomMobileNumber();
    }
    public String getPassword() {
        return password;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getNID() {
        return nid;
    }
    public String getMobileNumber() {
        return mobileNumber;
    }
}
