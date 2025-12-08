package com.pages;



import com.baseclass.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Author: Ashish
 * Date: 08/12/25
 * Description: TODO
 */


public class LoginPage {

    private WebDriver driver = BaseClass.getDriver();

    private By searchBox = By.xpath("//div[@class='_2SmNnR']/input");
    private By itemList = By.xpath("//div[@class='RG5Slk']");

    public void enterSearch(String text) {
        driver.findElement(searchBox).sendKeys(text);
        driver.findElement(searchBox).sendKeys(Keys.ENTER);
    }

    public void getItemList(){
        List<WebElement> list =driver.findElements(itemList);
        for (WebElement element: list){
            System.out.println(element.getText());
        }
    }
}