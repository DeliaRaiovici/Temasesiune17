
package com.delia.hapifyme.pages;

import com.codeborne.selenide.SelenideElement;
import com.delia.hapifyme.utils.Config;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class LoginPage {
    private final SelenideElement emailInput = $("#username, input[name='email'], input#email");
    private final SelenideElement passwordInput = $("#password, input[name='password']");
    private final SelenideElement submitBtn = $("button[type='submit'], button#login");
    private final SelenideElement errorBox = $(".alert.alert-danger, .error, #loginError");

    public void openLogin() {
        open(Config.baseUrl() + "/login_register.php");
    }

    public void login(String email, String password) {
        // Use provided credentials or fall back to Config defaults if empty
        String userEmail = email.isEmpty() ? Config.loginUser() : email;
        String userPassword = password.isEmpty() ? Config.loginPass() : password;
        
        emailInput.shouldBe(visible).setValue(userEmail);
        passwordInput.shouldBe(visible).setValue(userPassword);
        submitBtn.shouldBe(enabled).click();
    }

    public String getError() {
        return errorBox.shouldBe(visible).getText();
    }

    public boolean isLoggedIn() {
        return $(".nav .logout, a[href*='logout'], .user-menu").exists();
    }
}
