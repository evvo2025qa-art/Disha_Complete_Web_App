package pageObject;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import javax.xml.xpath.XPath;

import org.openqa.selenium.By.ByClassName;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import StepDefinition.Base;
import net.bytebuddy.asm.MemberSubstitution.FieldValue;


public class Login_Page extends Base{
 public  Login_Page() {
	 PageFactory.initElements(driver, this);
 }
	
	@FindBy(xpath = "//input[@type='email']")
	private WebElement emailTxt;
	@FindBy(xpath = "//input[@type='password']")
	private WebElement passwordTxt;
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement btnClick;
	
	@FindBy(xpath = "//h5[contains(text(),'Total Users')]")
	private WebElement totalUsers;
	@FindBy(xpath = "(//span[@class='h2 font-weight-bold mb-0'])[1]")
	private WebElement totalUsersCount;
	
	@FindBy(xpath = "(//h5[contains(text(),'Active Users')])[1]")
	private WebElement ActiveUsers;
	@FindBy(xpath = "(//span[@class='h2 font-weight-bold mb-0'])[2]")
	private WebElement ActiveUserCount;
	
	@FindBy(xpath = "(//h5[contains(text(),'In-Active Users')])[1]")
	private WebElement InActiveUsers;
	@FindBy(xpath = "(//span[@class='h2 font-weight-bold mb-0'])[3]")
	private WebElement InActiveUsersCount;
	
	@FindBy(xpath = "//a[contains(text(),'On Field Users')]")
	private WebElement OnFieldUsers;
	@FindBy(xpath = "(//span[@class='h2 font-weight-bold mb-0'])[4]")
	private WebElement OnFieldUsersCount;
	
	@FindBy(xpath = "//h6[contains(text(),'Pending ATP')]")
	private WebElement PendingATP;
	@FindBy(xpath = "(//div[@class='count'])[1]")
	private WebElement PendingATPCount;
	
	@FindBy(xpath = "//h6[contains(text(),'Approved ATP')]")
	private WebElement ApprovedATP;
	@FindBy(xpath = "(//div[@class='count'])[2]")
	private WebElement ApprovedATPCount;
	
	@FindBy(xpath = "//h5[contains(text(),'Latest ATP requests')]")
	private WebElement LatestATPrequests;
	@FindBy(xpath = "//div[@class='table-responsive']")
	private List<WebElement> LatestATPrequestsTable;
	
	@FindBy(xpath = "//thead[@class='thead-light']//tr//th")////thead[@class='thead-light']//tr//th
	private List<WebElement> list1Headers;
	
	@FindBy(xpath = "//tbody[@class='list']//tr//td")  ////tbody[@class='list']//tr//td
	private List<WebElement> list1;
	
	
	@FindBy(xpath = "//h5[contains(text(),'High priority tasks')]")
	private WebElement HighprioritytasksHeader;
	
	@FindBy(xpath = "//div[@class='headnumText']")
	private List<WebElement> HPHeader;
	
//	@FindBy(xpath = "(//div[@class='card-body'])[4]")
	@FindBy(xpath = "//div[@class='taskListWrap']")
	private List<WebElement> HPList;
	
	@FindBy(xpath = "(//div[@class='name'])")
	private String HPName;
	
	
	//graph Details
	@FindBy(xpath = "(//div[@class='cardTitle'])[2]")
	private List<WebElement> graphHeader;
	@FindBy(xpath = "//canvas[@class='chart-canvas']")
	private List<WebElement> graph;
	
	
	
	//detailed ATP 
	@FindBy(xpath = "//i[@class='icon-eye']")
	private List<WebElement> EyeIcon;
	
	
	//UserDetails
	@FindBy(xpath = "//div[@class='taskGroup']")
//	@FindBy(xpath = "//div[@class='taskGroupBg position-relative aptDetailsWrap mt-3']//div")
	private List<WebElement> userDetails;
	
	
	//Specific user ATPDETAILS
	@FindBy(xpath = "//thead[@class='thead-light']//th")
	private List<WebElement> ATPDetailsHeaders;
	
	@FindBy(xpath = "//tbody[@class='list']//tr//td")
	private List<WebElement> SpecificUserATPDetails;
	
	
	
	
	public void setup(String key) throws FileNotFoundException, IOException {
//		browserLaunch();
		ScreenMax();
		launchTime();
		getURL(propertyMethod(key));
	
	}
	public void login_cred(String email,String password) {
		emailTxt.click();
		emailTxt.sendKeys(email);
		passwordTxt.click();
		passwordTxt.sendKeys(password);
	}
	
	public void clickBtn() {
		btnClick.click();
	}
//	public String NavDashboard() {
//		String txt = driver.getTitle();
//		return txt;
//		
		
//	}
	
	public void WidgetCount() {
		String totalUsers1 = totalUsers.getText();
//		System.out.println(totalUsers1);
		String totalUsersCount1 = totalUsersCount.getText();
		System.out.println(totalUsers1+":"+totalUsersCount1);
		
		String ActiveUsers1 = ActiveUsers.getText();
		String ActiveUserCount1 = ActiveUserCount.getText();
		System.out.println(ActiveUsers1+":"+ActiveUserCount1);
		
		String InActiveUsers1 = InActiveUsers.getText();
		String InActiveUsersCount1 = InActiveUsersCount.getText();
		System.out.println(InActiveUsers1+":"+InActiveUsersCount1);
		
		String OnFieldUsers1 = OnFieldUsers.getText();
		String OnFieldUsersCount1 = OnFieldUsersCount.getText();
		System.out.println(OnFieldUsers1+":"+OnFieldUsersCount1);
		
		String PendingATP1 = PendingATP.getText();
		String PendingATPCount1 = PendingATPCount.getText();
		System.out.println(PendingATP1+":"+PendingATPCount1);
		
		String ApprovedATP1 = ApprovedATP.getText();
		String ApprovedATPCount1 = ApprovedATPCount.getText();
		System.out.println(ApprovedATP1+":"+ApprovedATPCount1);
		
		String LatestATPrequests1 = LatestATPrequests.getText();
		System.out.println("Current Details of : "+LatestATPrequests1);
		
		
		
		
		
		 int[] columnWidths = new int[]{10, 22, 1, 15, 32, 15, 12, 10};  
		
//		for (WebElement headers: list1Headers) {
//			System.out.printf("%-25s",headers.getText());
//		}
		 
		 
		
		System.out.println();
		int TotalColumn = list1Headers.size();
		
		for (int i=0; i<list1Headers.size();i++) {
			System.out.printf("%-" + columnWidths[i] + "s",list1Headers.get(i).getText());
		}
		System.out.println();
		  for (int width : columnWidths) {
		        System.out.print("-".repeat(width));
		    }
		    System.out.println();
		
		
		for(int i=0; i<list1.size();i++) {
			System.out.printf("%-" + columnWidths[i % TotalColumn] + "s",list1.get(i).getText());
		
		if((i+1)%TotalColumn==0) {
			System.out.println();
		}
		}
		
		System.out.println();
		System.out.println();
		String HighprioritytasksHeader1 = HighprioritytasksHeader.getText();
		System.out.println("Current Details of : "+HighprioritytasksHeader1);
		System.out.println();
	
		int size = HPHeader.size();
		for(WebElement HPHeader1:HPHeader) {
			System.out.println(HPHeader1.getText());
		}
		System.out.println();
		System.out.println();
		int size2 = HPList.size();
//		for (WebElement HPList1: HPList) {
//			System.out.println(HPList1.getText());
//		}
		for (int i=0; i<HPList.size();i++) {
			System.out.println("-------------");
			System.out.println(HPList.get(i).getText());			
			System.out.println("-------------");
	}
		//Graph Details
		System.out.println();
		int size4 = graphHeader.size();
		for(int i=0; i<size4;i++) {
			System.out.println(graphHeader.get(i).getText());
		}
		System.out.println("-------------");
		int size3 = graph.size();
		for(int i=0;i<size3;i++) {
			System.out.println(graph.get(i).getText());
		}
	}
	public void userATPList() {
		int[] column = new int[] {10,10, 32, 15, 15, 38, 35, 10, 30, 30, 25, 22, 10, 10};
		System.out.println();	
		
		 int sizeATPDetailsHeaders = ATPDetailsHeaders.size();
		 for(int i=0; i<sizeATPDetailsHeaders; i++) {
			 System.out.printf("%-" + column[i] + "s",ATPDetailsHeaders.get(i).getText());
		 }System.out.println();
		  for (int width : column) {
		        System.out.print("-".repeat(width));
		    }
		    System.out.println();
		    
		    for(int j=0; j<SpecificUserATPDetails.size(); j++) {
		    	System.out.printf("%-" + column[j % sizeATPDetailsHeaders] + "s",SpecificUserATPDetails.get(j).getText());
		    
		    if((j+1)%sizeATPDetailsHeaders==0) {
				System.out.println();
			}}
	}
	
	public void detaiedATP() throws InterruptedException {
		int sizeEyeIcon = EyeIcon.size();
		
		Load();
		for (int i=0; i<sizeEyeIcon; i++) {
			
			EyeIcon.get(i).click();
			int sizeUserDetails = userDetails.size();
		for(int j=0; j<sizeUserDetails;j++) {
			System.out.println(userDetails.get(j).getText());
			
			
		}
		userATPList();
//			for (WebElement userDetails1 : userDetails ) {
//				System.out.println(userDetails1.getText());
//			}
//		
			driver.navigate().back();
			System.out.println();
		}
		
		
		 
		
	}
	
	

}

