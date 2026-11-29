void main(){
    var repository = new UserRepository();
    var authService = new AuthService(repository);
    new LoginScreen(authService);


}