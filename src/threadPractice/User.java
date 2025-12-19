package threadPractice;

public class User {

    public String userName;
    public int userId;
    public String email;

    public User(UserBuilder userBuilder) {
        this.userName = userBuilder.userName;
        this.userId = userBuilder.userId;
        this.email = userBuilder.email;
    }

    public static class UserBuilder {

        public String userName;
        public int userId;
        public String email;

        public UserBuilder setUserName(String userName) {
            this.userName = userName;
            return this;
        }

        public UserBuilder setUserId(int userId) {
            this.userId = userId;
            return this;
        }

        public UserBuilder setEmail(String email) {
            this.email = email;
            return this;
        }

        public User build() {
            return  new User(this);
        }
    }

    public static void main(String[] args) {
        User mehul =  new UserBuilder().setEmail("mehul").setUserId(1).setEmail("@gmail.com").build();
        System.out.println(mehul.userId);
    }
}
