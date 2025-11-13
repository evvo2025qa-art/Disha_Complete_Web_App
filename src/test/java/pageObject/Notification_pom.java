package pageObject;

import java.util.List;
import java.util.Random;

import org.apache.commons.math3.fraction.ProperBigFractionFormat;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import StepDefinition.Base;
import net.bytebuddy.asm.MemberSubstitution.FieldValue;

public class Notification_pom extends Base {

	public Notification_pom() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Notification']")
	private WebElement btnNotification;
	@FindBy(xpath = "//div[@class='pageTitleWrap']")
	private WebElement headers;
	@FindBy(xpath = "//h5[text()='Push Notification']")
	private WebElement PushHeader1;
	@FindBy(xpath = "//button[@id='email-tab']")
	private WebElement EmailTab;
	@FindBy(xpath = "(//h5[contains(normalize-space(text()),'Email Notification')])[1]")
	private WebElement EmailTabHeader;
//	@FindBy(xpath = "//h5[text()='Email Notification']")
//	private WebElement EmailHeader4;
	@FindBy(xpath = "//a[@data-target='#addNewNotification']")
	private WebElement btnAddNewNotification;

	// get the Notification details
//	@FindBy(xpath = "//thead[@class='thead-light']//tr//th")
	@FindBy(xpath = "(//thead[@class='thead-light'])[1]//tr//th")
	private List<WebElement> HeaderPush;

	@FindBy(xpath = "//tbody[@class='list']//tr//td")
	private List<WebElement> pushList;

	// add Notification
	@FindBy(xpath = "//a[contains(normalize-space(text()),'Add New Notification')]")
	private WebElement btnAddPushNotification;

	@FindBy(xpath = "//input[@id='push_title']")
	private WebElement addPushTitle;

	@FindBy(xpath = "//textarea[@id='pushmessage']")
	private WebElement addPushMessage;

	@FindBy(xpath = "(//div[@class='customRadioBox'])[1]")
	private WebElement btnAllUser;

	@FindBy(xpath = "(//input[@class='btn btn-primary  w-100'])[1]")
	private WebElement submitPush;
	
	@FindBy(xpath = "(//a[contains(text(),'OK')])[3]")
	private WebElement btnOK;

	// Click the Eye Icon and get the detailed Push Notification Details

	@FindBy(xpath = "//i[@class='icon-eye']")
	private List<WebElement> EyeIconPush;

//	@FindBy(xpath = "(//div[@class='bgFields'])[2]")
	@FindBy(xpath = "(//div[@class='bgFields'])[2]//div")
	private List<WebElement> detailedpushNotify;

	@FindBy(xpath = "(//div[@class='bgFields'])[2]//div//div")
	private List<WebElement> pushValues;

	@FindBy(xpath = "(//div[@class='bgFields'])[1]//div//label")
	private List<WebElement> pushHeader;

	@FindBy(xpath = "(//button[contains(text(),'OK')])[2]")
//	@FindBy(xpath = "(//div//button//span[@class='icon-popup-close'])[3]")
//	@FindBy(xpath = "//div[@class='modal fade show']")
	private WebElement closeDetailPushView;
	
	
	//Email page
	@FindBy(xpath = "(//thead[@class='thead-light'])[2]//tr//th")
	private List<WebElement> emailListHeader;
	
	@FindBy(xpath = "(//tbody[@class='list'])[2]//tr//td")
	private List<WebElement> DetailedEmailView;
	
	@FindBy(xpath = "(//button[contains(normalize-space(text()),'Email Notification')] )[2]")
	private WebElement addEmailNotify;
	
	@FindBy(xpath = "//input[@id='title']")
	private WebElement EmailTitleField;
	
	@FindBy(xpath = "//textarea[@id='message']")
	private WebElement EmailMessageField;
	
	@FindBy(xpath = "//input[@id='cc_email']")
	private WebElement ccEmail;
	
	@FindBy(xpath = "//input[@value='emailAllUsers']")
	private WebElement AllUserSendEmail;
	
	@FindBy(xpath = "//input[@id='selectUser']")
	private WebElement selectedUser;
	
	@FindBy(xpath = "//input[@id='user_input']")
	private WebElement selectedEmail;
	
	@FindBy(xpath = "//input[@value='sendNow']")
	
	private WebElement sendNowPublish;
	
	@FindBy(xpath = "(//div[@class='submitWrap mt-4 mb-3']//input[@type='submit'])[2]")
	private WebElement btnEmailSubmit;
	
	@FindBy(xpath = "(//div[@class='modal-content']//a[contains(text(),'OK')])[1]")
	private WebElement emailSuccessOk;
	
	
	//Pagination for Push notification
	
	@FindBy(xpath = "//div[@id='la']//div[@class='pagination justify-content-end mb-0']//a[contains(text(),'Next')]")
	private WebElement btnNextPush;
	
	@FindBy(xpath = "//div[@id='la']//div[@class='pagination justify-content-end mb-0']//a[contains(text(),'Last')]")
	private WebElement btnLastPushNotify;
	
	//Push Page Preceding Sibling
	@FindBy(xpath = "//div[@id='la']//div[@class='pagination justify-content-end mb-0']//a[contains(text(),'Next')]/preceding-sibling::a[1]")
	private WebElement totalPushPage;
	
	//Pagination for Email Notification
	@FindBy(xpath = "//div[@id='ah']//div[@class='pagination justify-content-end mb-0']//a[contains(text(),'Last')]")
	private WebElement btnLastEmail;
	
	@FindBy(xpath = "//div[@id='ah']//div[@class='pagination justify-content-end mb-0']//a[contains(text(),'Next')]")
	private WebElement btnNextEmail;
	
	//Email page Preceding sibling
	@FindBy(xpath = "//div[@id='ah']//div[@class='pagination justify-content-end mb-0']//a[contains(text(),'Next')]/preceding-sibling::a[1]")
	private WebElement totalEmailPage;
	
	
	
	
	

	public void notifications() throws InterruptedException {
		btnNotification.click();
		String text = PushHeader1.getText();
		System.out.println(text);
		addNewPushnotification();
		launchTime();
//		pushNotificationList1();
		paginationPush();
		launchTime();
//		detailedViewPushNotification();

	}
//Email details 
	public void Headers() {
		launchTime();
		addNewEmail();
		launchTime();
//		EmailTab.click();
//		EmailList();
		paginationEmail();
		
		

	}

	public void NotificationTitle() {
		String title = driver.getTitle();
		System.out.println(title);
	}

	public void NotificationURL() throws InterruptedException {
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
//		addNewPushnotification();
//		launchTime();
//		pushNotificationList1();
//		launchTime();
//		detailedViewPushNotification();
//	pushNotificationList1();
	}

	// Add Push Notification
	public void addNewPushnotification() {
		int a;
		int b;
		Random r = new Random();
		a = r.nextInt(8000000);
//		System.out.println(Integer.toString(a));
		Integer.toString(a);
		b = r.nextInt(700000000);
//		 System.out.println(Integer.toString(b));
		Integer.toString(b);
		launchTime();
		btnAddPushNotification.click();
		addPushTitle.click();
		addPushTitle.sendKeys("push Title: " + a);
		launchTime();
		addPushMessage.click();
		addPushMessage.sendKeys("Push Message: " + b);

		btnAllUser.click();
		submitPush.click();
		btnOK.click();

	}

	// List of Push Notification
	public void pushNotificationList1() {

		int[] column = new int[] { 10, 30, 32, 20, 10, 10 };
		System.out.println();
		int sizeHeaderPush = HeaderPush.size();
		for (int i = 0; i < sizeHeaderPush; i++) {
			System.out.printf("%-" + column[i] + "s", HeaderPush.get(i).getText());
		}
		System.out.println();
		for (int width : column) {
			System.out.print("-".repeat(width));
		}
		System.out.println();
//		int sizepushList = pushList.size();
		for (int j = 0; j < pushList.size(); j++) {
			System.out.printf("%-" + column[j % sizeHeaderPush] + "s", pushList.get(j).getText());
			if ((j + 1) % sizeHeaderPush == 0) {
				System.out.println();
			}
		}
	}

	// get The detailed push notification
//	public void detailedViewPushNotification() {
//		launchTime();
//		int sizeEyeIconPush = EyeIconPush.size();
//		for (int i=0; i<sizeEyeIconPush;i++) {
//			EyeIconPush.get(i).click();
//			for (int j=0;j<detailedpushNotify.size();j++) {
//				System.out.println(detailedpushNotify.get(j).getText());
//			}
////			try {
////			closeDetailPushView.click();
////			}catch(Exception a){
////				System.out.println("Error");
////			}
//			launchTime();
//			closeDetailPushView.click();
//			System.out.println();
//		}
//		
//	}

	// Click the Eye Icon
	public void detailedview() {
		int sizepushHeader = pushHeader.size();
		for (int i = 0; i < sizepushHeader; i++) {
			pushHeader.get(i).getText();
			for (int j = 0; j < pushValues.size(); j++) {
				System.out.println(pushValues.get(j).getText());
			}
		}

	}

	public void detailedViewPushNotification() throws InterruptedException {
		launchTime();
		Load();
		int sizeEyeIconPush = EyeIconPush.size();
		for (int i = 0; i < sizeEyeIconPush; i++) {
			EyeIconPush.get(i).click();
			detailedview();

			try {
				closeDetailPushView.click();
			} catch (ElementClickInterceptedException e) {
				System.out.println("Failed to click on the OK button: " + e.getMessage());
			}
		}
	}
	
	//Add new Email Notification
	public void addNewEmail() {
		
		int c;
		int d;
		EmailTab.click();
		String textEmailTab = EmailTab.getText();
		System.out.println("Current Tab Header is : "+textEmailTab);
		btnAddPushNotification.click();
		addEmailNotify.click();
		
		Random random = new Random();
		 c = random.nextInt(888888888);
		 Integer.toString(c);
//		System.out.println(c);
		 d = random.nextInt(888888888);
		 Integer.toString(d);
//		System.out.println(d);
		 launchTime();
		 EmailTitleField.click();
		 EmailTitleField.sendKeys("Email title: "+c);
		 launchTime();
		 EmailMessageField.click();
		 EmailMessageField.sendKeys("Email Message: "+d);
		 
		 ccEmail.click();
		 ccEmail.sendKeys("nandhakumar@evvotechnology.com");
		
		 selectedUser.click();
		 selectedEmail.click();
		 selectedEmail.sendKeys("Nandha Kumar");
		 
		 launchTime();
		 sendNowPublish.click();
//		 sendNowPublish.click();
		 btnEmailSubmit.click();
		 
		 emailSuccessOk.click();
	}
	public void EmailList() {
		
		EmailTab.click();
		launchTime();
		System.out.println();
		
		int[] column = new int[] { 10, 30, 32, 20, 10, 10 };
		System.out.println();
		launchTime();
		int sizeemailListHeader = emailListHeader.size();
		for(int i=0; i<sizeemailListHeader; i++) {
			System.out.printf("%-"+column[i]+"s",emailListHeader.get(i).getText());
			
		}System.out.println();
		for(int width: column) {
			System.out.print("-".repeat(width));
		}System.out.println();
		int sizeDetailedEmailView = DetailedEmailView.size();
		for(int j=0; j<sizeDetailedEmailView; j++) {
			System.out.printf("%-"+column[j%sizeemailListHeader]+"s",DetailedEmailView.get(j).getText());
			if((j+1)%sizeemailListHeader==0) {
				System.out.println();
			}
		}
	}
	public void paginationPush() {
//		pushNotificationList1();
		int texttotalPushPage;
		texttotalPushPage = Integer.parseInt(totalPushPage.getText());
		System.out.println("Total Pages Available in Push notification Page : " +texttotalPushPage);
		System.out.println();
		pushNotificationList1();
		
		for(int i=0; i<texttotalPushPage-1; i++) {
			if(btnNextPush.isEnabled()) {
				btnNextPush.click();
				pushNotificationList1();
			}else {
				System.out.println("No page available");
			}
		}
	}
	
	public void paginationEmail() {
		
		
		EmailList();
		launchTime();
		int texttotalEmailPage;
		texttotalEmailPage = Integer.parseInt(totalEmailPage.getText()) ;
		System.out.println("Total pages available in Email Notification page : "+texttotalEmailPage);
		EmailList();
		System.out.println();
		
		for(int i=0; i<texttotalEmailPage-1; i++) {
			if(btnNextEmail.isEnabled()) {
				btnNextEmail.click();
				EmailList();
			}else {
				System.out.println("No pages Available");
			}
		}
	}
	
	

}
