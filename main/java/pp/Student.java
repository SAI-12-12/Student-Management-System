
package pp;

public class Student {

    private int id;
    private String name;
    private String email;
    private String password;
    private String course;
    private String phone;
    private String address;
    private byte[] image;
    private String imageType;
    private String imageName;
    private String role;

    public Student() {

    }

    public Student(int id, String name, String email, String password,
                   String course, String phone, String address,
                   byte[] image, String imageType, String imageName) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.course = course;
        this.phone = phone;
        this.address = address;
        this.image = image;
        this.imageType = imageType;
        this.imageName = imageName;
    }

    // ID
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // Email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Course
    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // Phone
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    // Address
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Image
    public byte[] getImage() {
        return image;
    }

    public void setImage(byte[] image) {
        this.image = image;
    }

    // Image type
    public String getImageType() {
        return imageType;
    }

    public void setImageType(String imageType) {
        this.imageType = imageType;
    }

    // Image name
    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    // Role: admin or student
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
