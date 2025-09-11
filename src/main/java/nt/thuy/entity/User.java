//package nt.thuy.entity;
//
//import java.io.Serializable;
//import java.util.List;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@AllArgsConstructor
//@NoArgsConstructor
//@Data
//
//@Entity
//@Table(name="users")
//public class User implements Serializable{
//	private static final long serialVersionUID = 1L;
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private int id;
//
//    @Column(unique = true, nullable = false)
//    private String username;
//
//    @Column(nullable = false)
//    private String password;
//
//    private int roleid; // 1-user, 2-manager, 3-admin
//    @Column(name = "image", length = 255)
//    private String image; // lưu tên file ảnh
//
//
//    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
//    private List<Category> categories;
//
//    //public User() {}
//
//    public User(int id, String username, String password, int roleid) {
//        this.id = id;
//        this.username = username;
//        this.password = password;
//        this.setRoleid(roleid);
//    }
////    public int getId() {
////        return id;
////    }
////
////    public void setId(int id) {
////        this.id = id;
////    }
////
////	public int getRoleid() {
////		return roleid;
////	}
////
////	public void setRoleid(int roleid) {
////		this.roleid = roleid;
////	}
////	public String getUsername() {
////        return username;
////    }
////
////    public void setUsername(String username) {
////        this.username = username;
////    }
////
////    public String getPassword() {
////        return password;
////    }
////
////    public void setPassword(String password) {
////        this.password = password;
////    }
////
////    public List<Category> getCategories() {
////        return categories;
////    }
////
////    public void setCategories(List<Category> categories) {
////        this.categories = categories;
////    }
//}
package nt.thuy.entity;

import jakarta.persistence.*;

@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullname;
    private String phone;
    private String image;   // lưu tên file ảnh

    private String username;
    private String password;

    private int roleid;     // 1 = user, 2 = manager, 3 = admin

    // Getter Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public int getRoleid() { return roleid; }
    public void setRoleid(int roleid) { this.roleid = roleid; }
}
