package pageObject;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import StepDefinition.Base;

public class RolesAndPermission_pom  extends Base{
public RolesAndPermission_pom(){
	PageFactory.initElements(driver, this);
}

@FindBy(xpath = "//span[contains(text(),'Roles & Permission')]")
private WebElement btnRP;
@FindBy(xpath = "//div[@class='pageTitleWrap']")
private WebElement RPTitle;
@FindBy(xpath = "//div[@class='container-fluid mt--7']")
List<WebElement>allroles ;


@FindBy(xpath = "//a[contains(text(),'Add New Role')]")
private WebElement btnAddNewRole;
@FindBy(xpath = "//input[@id='roleName']")
private WebElement roleNameField;
@FindBy(xpath = "(//input[@id='atpAll'])")
private WebElement checkboxATP;
@FindBy(xpath = "//button[contains(text(),'Submit')]")
private WebElement submitNewRole;
@FindBy(xpath = "//button[@id='okButton']")
private WebElement successOkBtn;


public void btnRP() {
	btnRP.click();
}

public void RPTitle() {
	String attribute = RPTitle.getText();
	System.out.println(attribute);
}
public void allroles() {
	for(WebElement roles: allroles) {
		String text = roles.getText();
		System.out.println(text);
	}
}
public void btnAddNewRole() {
	btnAddNewRole.click();	
}
public void roleNameField() {
	launchTime();

	roleNameField.click();
	roleNameField.sendKeys("abc");
}
public void checkboxATP() {
	launchTime();
	checkboxATP.click();
}
public void submitNewRole() {
	submitNewRole.click();
}
public void successOkBtn() {
	successOkBtn.click();
}
}
