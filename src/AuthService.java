public class AuthService {
    private final UserRepository repository;
    public AuthService(UserRepository repository){
        this.repository = repository;
    }
    public void register(String email, String password){
        if (repository.findByEmail(email) != null)
            {throw new IllegalArgumentException("this email is already being used");}
        if (password == null || password.length() < 6)
            {throw new IllegalArgumentException("Password is less than 6 characters");}
        var user = new User(email, password);
        repository.save(user);
    }
    public User login(String email, String password){
        var user = repository.findByEmail(email);
        if (user == null)
        {throw new IllegalArgumentException("User does not exist");}
        if (password == null)
        {throw new IllegalArgumentException("password invalid");}
        if (!password.equals(user.password()))
        {throw new IllegalArgumentException("wrong password");}
        return user;
    }

}
