void main(){
    var repository = new UserRepository();
    var authService = new AuthService(repository);
    authService.register("jonasbrothers231@gmail.com", "1234019");
    var authTest = authService.login("jonasbrothers231@gmail.com", "1234019");
    try {authService.login("amolol@yaho.br", "lol123");} catch(IllegalArgumentException e) {IO.println(e.getMessage());}
    new LoginScreen(authService);


}