
package com.delia.hapifyme.pages;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class FeedPage {
    private final SelenideElement newPostTextarea = $("textarea#newPost, textarea[name='message'], textarea.post-input");
    private final SelenideElement postButton = $("button#publish, button[type='submit'].publish, button.post");
    private final SelenideElement feedContainer = $("#feed, .feed, .posts");

    public void openFeed() { open("/index.php"); }

    public void createPost(String message) {
        newPostTextarea.shouldBe(visible).setValue(message);
        postButton.shouldBe(enabled).click();
    }

    public boolean isPostVisible(String message) {
        return feedContainer.shouldBe(visible).$x(".//*[contains(text(), '" + message + "')]").exists();
    }
}
