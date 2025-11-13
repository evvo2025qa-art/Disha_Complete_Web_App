package pageObject;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import StepDefinition.Base;

public class TechnicalTickets_pom extends Base{
	public TechnicalTickets_pom() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[contains(text(),'Technical Tickets')]")
	private WebElement btnTechnicalTickets;
	@FindBy(xpath = "//h5[@class='mb-0 d-flex align-items-center']")
	private WebElement headers;
	
	@FindBy(xpath = "//thead[@class='thead-light']//tr//th")
	private List<WebElement> titleList;
	@FindBy(xpath = "//tbody[@class='list']//tr//td")
	private List<WebElement> ticketList;
	
	@FindBy(xpath = "//button[@class='btn btn-info view-technicalticket-btn']")
	private WebElement eyeIconTC;
	
	
	
	
	//Eye Icon
	@FindBy(xpath = "//i[@class='icon-eye']")
	private List<WebElement> eyeIcon;
	
	@FindBy(xpath = "//div[contains(text(),'Technical Tickets Details')]")
	private WebElement headerTicketDetails;
	
	@FindBy(xpath = "//div[@class='taskGroup']")
	private List<WebElement>userTicketDetails;
	
	@FindBy(xpath = "//button[contains(text(),'OK')]")
	private WebElement closebtn;
	
	
	public void btnTC() {
		btnTechnicalTickets.click();
	}
	public void header() {
		String headers1 = headers.getText();
		System.out.println("Current page : "+headers1);
	}
	public void detailedTicketView() {
		pageTitle();
		launchTime();
		int sizeEyeIcon = eyeIcon.size();
		for (int i=0;i<sizeEyeIcon;i++) {
			eyeIcon.get(i).click();	
			
		for (int j=0; j<userTicketDetails.size();j++) {
			System.out.println(userTicketDetails.get(j).getText());
			launchTime();
			closebtn.click();
		}
		launchTime();
		pageTitle();
		
		}
		
	}
	
	
	
	public void pageTitle() {
		
		String title = driver.getTitle();
		System.out.println(title);
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		
		
		int[] column =new int[] {6, 20, 15, 30, 30, 15, 15, 10};
		System.out.println();
		
		
		int TCtitleSize = titleList.size();
		for (int i=0; i<titleList.size();i++) {
//			System.out.println("-----");
			System.out.printf("%-"+column[i]+"s",titleList.get(i).getText());
		}
		System.out.println();
		for(int width:column) {
			System.out.print("-".repeat(width));
		}
		System.out.println();
		
//		int ticketList1 = ticketList.size();
		for(int i =0; i<ticketList.size();i++) {
			
			System.out.printf("%-"+column[i%TCtitleSize]+"s",ticketList.get(i).getText());
			if((i+1)%TCtitleSize==0) {
				System.out.println();
				
			}
		}
		
	}
}

	
