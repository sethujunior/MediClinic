package cput.ac.za.domain;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userID;
    private String username;
    private String password;
    @Enumerated(EnumType.STRING)
    private Role role;

    public User() {
    }

    public User(Builder builder) {
        this.userID = builder.userID;
        this.username = builder.username;
        this.password = builder.password;
        this.role = builder.role;
    }

    public long getUserID() {
        return userID;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "User{" +
                "userID=" + userID +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", role=" + role +
                '}';
    }

    public static class Builder {

        private long userID;
        private String username;
        private String password;
        private Role role;

        public Builder setUserID(long userID) {
            this.userID = userID;
            return this;
        }

        public Builder setUsername(String username) {
            this.username = username;
            return this;
        }

        public Builder setPassword(String password) {
            this.password = password;
            return this;
        }

        public Builder setRole(Role role) {
            this.role = role;
            return this;
        }

        public Builder copy(User user) {
            this.userID = user.getUserID();
            this.username = user.getUsername();
            this.password = user.getPassword();
            this.role = user.getRole();
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}